/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Entidades.Ciclos;
import Entidades.Cuentas;
import Entidades.Dettransaccion;
import Entidades.Dettransacciones;
import Entidades.Transaccion;
import ModeloDao.DaoCiclo;
import ModeloDao.DaoCuenta;
import ModeloDao.DaoDetalleTransaccion;
import ModeloDao.DaoDetalleTransacciones;
import ModeloDao.DaoTrasaccion;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.SimpleDateFormat;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class ServletTransaccion extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            RequestDispatcher despachador = null;
            String pagina = request.getServletPath();

            String tipo = request.getParameter("tipo");
            if (pagina.equals("/mostrarTransaccion.do")) {

                java.util.Date date = new java.util.Date();
                SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

                DaoTrasaccion dao = new DaoTrasaccion();
                Transaccion tra = new Transaccion();
                DaoDetalleTransaccion daodetalles = new DaoDetalleTransaccion();

                String a = formato.format(date);
                Date fechaPartida = Date.valueOf(a);

                tra.setFecha(fechaPartida);

                request.setAttribute("ListaDetalle", daodetalles.obtenerlistaDetalleTransaccionesDelDia(a));
                request.setAttribute("ListaTra", dao.obtenerlistaTransaccionesDelDia(a));

                tra.setPartida(dao.obtenerlistaTransacciones().size() + 1);
                request.setAttribute("transaccion", tra);
                despachador = request.getRequestDispatcher("LibroDiario.jsp");
            } else if (tipo.equals("guardar")) {
                DaoTrasaccion dao = new DaoTrasaccion();
                String[] codigo = request.getParameterValues("codigo[]");

                for (int i = 0; i < codigo.length; i++) {
                    if (String.valueOf(codigo[i]).contains("R")) {
                        codigo[i] = codigo[i].substring(0, Integer.parseInt(String.valueOf(codigo[i].length() - 2)));
                    }
                }

                String[] cargo = request.getParameterValues("cargo[]");
                String[] abono = request.getParameterValues("abono[]");
                String partida = String.valueOf(dao.obtenerlistaTransacciones().size() + 1);
                String referencia = request.getParameter("referencia");
                Date fecha = Date.valueOf(request.getParameter("fecha"));
                boolean ValidarSaldo = true;
                String json; // para enviar datos a ajax

                DaoCiclo daoCiclo = new DaoCiclo();
                DaoDetalleTransaccion daodetalle = new DaoDetalleTransaccion();
                DaoCuenta daocuenta = new DaoCuenta();

                Cuentas cuenta = new Cuentas();
                Ciclos ciclo = new Ciclos();

                Date fechaI = (Date) daoCiclo.ListaCiclos().get(0).getInicio();
                Date fechaF = (Date) daoCiclo.ListaCiclos().get(0).getFin();

                if ((fechaI.before(fecha) && fecha.before(fechaF)) || (fecha.equals(fechaI) || fecha.equals(fechaF))) {// FECHA CORRECTA
                    double saldoCuenta = 0;

                    for (int i = 0; i < codigo.length; i++) {
                        cuenta = daocuenta.obtenerCuenta(codigo[i]);
                        int cantidadDatos = daodetalle.obtenerlistaDetalleTrasCuenta(String.valueOf(codigo[i])).size();// la cantidad de transacciones en caso que empieze 

                        double car = 0;
                        double abo = 0;
                        saldoCuenta = 0;

                        if (cargo[i].equals("")) {
                            abo = Double.parseDouble(String.valueOf(abono[i]));
                        } else {
                            car = Double.parseDouble(String.valueOf(cargo[i]));
                        }

                        if (cuenta.getSaldo().equals("DEUDORA")) { // ACTIVO MENOS PASIVO
                            if (cantidadDatos == 0 && abo > 0) {
                                ValidarSaldo = false;

                                json = "{\"cuenta\":\"" + cuenta.getNombre() + "\",\"mensaje\":\"" + "No cuenta con suficiente saldos en la Cuenta " + "\",\"envio\":\"" + "1" + "\"}";
                                out.print(json);
                                break;
                            } else if (cantidadDatos > 0) {
                                for (Dettransaccion detalle : daodetalle.obtenerlistaDetalleTrasCuenta(String.valueOf(codigo[i]))) {
                                    double CargoD = Double.parseDouble(String.valueOf(detalle.getCargo()));
                                    double AbonoD = Double.parseDouble(String.valueOf(detalle.getAbono()));

                                    if (CargoD > 0) { // ACTIVO MENOS PASIVO
                                        saldoCuenta += CargoD;
                                    } else if (AbonoD > 0) {// PASIVO MENOS ATIVOS
                                        saldoCuenta -= AbonoD;
                                    }
                                }

                                if (abo > saldoCuenta) {// SOLO EL ABONO DEBE RESTAR AL SALDO
                                    ValidarSaldo = false;
                                    json = "{\"cuenta\":\"" + cuenta.getNombre() + "\",\"mensaje\":\"" + "El saldo de la Cuenta no es suficiente para dicha transaccion " + "\",\"envio\":\"" + "1" + "\"}";
                                    out.print(json);
                                    break;
                                }

                            }

                        } else if (cuenta.getSaldo().equals("ACREEDORA")) {// PASIVO MENOS ATIVOS

                            if (cantidadDatos == 0 && car > 0) {
                                ValidarSaldo = false;
                                json = "{\"cuenta\":\"" + cuenta.getNombre() + "\",\"mensaje\":\"" + "No cuenta con suficiente saldos en la Cuenta " + "\",\"envio\":\"" + "1" + "\"}";
                                out.print(json);
                                break;
                            } else if (cantidadDatos > 0) {
                                for (Dettransaccion detalle : daodetalle.obtenerlistaDetalleTrasCuenta(String.valueOf(codigo[i]))) {
                                    double CargoD = Double.parseDouble(String.valueOf(detalle.getCargo()));
                                    double AbonoD = Double.parseDouble(String.valueOf(detalle.getAbono()));

                                    if (AbonoD > 0) { // ACTIVO MENOS PASIVO
                                        saldoCuenta += AbonoD;
                                    } else if (CargoD > 0) {// PASIVO MENOS ATIVOS
                                        saldoCuenta -= CargoD;
                                    }
                                }

                                if (car > saldoCuenta) {
                                    ValidarSaldo = false;
                                    json = "{\"cuenta\":\"" + cuenta.getNombre() + "\",\"mensaje\":\"" + "El saldo de la Cuenta no es suficiente para dicha transaccion " + "\",\"envio\":\"" + "1" + "\"}";
                                    out.print(json);
                                    break;
                                }

                            }
                        }

                    }

                } else {

                    ValidarSaldo = false;
                    json = "{\"dato\":\"" + "INCORRECTO" + "\"}";
                    out.print(json);

                }
                if (ValidarSaldo == true) {

                    DaoTrasaccion daotra = new DaoTrasaccion();
                    DaoDetalleTransaccion detalle = new DaoDetalleTransaccion();
                    DaoDetalleTransacciones daodetallestras = new DaoDetalleTransacciones();

                    Transaccion tra = new Transaccion();
                    Dettransaccion dt = new Dettransaccion();
                    Dettransacciones dtra = new Dettransacciones();

                    DaoCuenta daoc = new DaoCuenta();

                    //transaccion(PARTIDA)
                    if(daotra.listaTransaccionesTodas().isEmpty()){
                            tra.setId(1);
                        }else{
                             tra.setId(daotra.listaTransaccionesTodas().get(0).getId() + 1);//-------------------------------
                        }                    
                    tra.setDescripcion(referencia);
                    tra.setFecha(fecha);
                    tra.setPartida(Integer.parseInt(partida));
                    tra.setCiclos(daoCiclo.ListaCiclos().get(0));
                    daotra.GuardarTransacciones(tra);
                    for (int i = 0; i < codigo.length; i++) {

                        double cargos = 0;
                        double abonos = 0;

                        if (cargo[i].equals("")) {
                            abonos = Double.parseDouble(String.valueOf(abono[i]));
                        } else {
                            cargos = Double.parseDouble(String.valueOf(cargo[i]));
                        }
                        //detransaccion
                        if(detalle.obtenerlistaCompleta().isEmpty()){
                            dt.setId(1);
                        }else{
                            dt.setId(detalle.obtenerlistaCompleta().get(0).getId() + 1);//---------------------------------------------
                        }
                        
                        dt.setTransaccion(tra);
                        dt.setCuentas(daocuenta.obtenerCuenta(codigo[i]));
                        dt.setCargo(BigDecimal.valueOf(cargos));
                        dt.setAbono(BigDecimal.valueOf(abonos));
                        detalle.GuardarDetalleTransacciones(dt);

                        //dettransacciones
                        if(daodetallestras.obtenerlista().isEmpty()){
                            dtra.setId(1);
                        }else{
                            dtra.setId(daodetallestras.obtenerlista().get(0).getId()+ 1);//---------------------------------------------
                        }                        
                        dtra.setTransaccion(tra);
                        dtra.setCuentas(daocuenta.obtenerCuenta(codigo[i]));
                        dtra.setCargo(BigDecimal.valueOf(cargos));
                        dtra.setAbono(BigDecimal.valueOf(abonos));
                        daodetallestras.GuardarDetalleTransacciones(dtra);

                        dtra.setCuentas(daoc.obtenerCuenta(dtra.getCuentas().getCpadre()));

                        while (dtra.getCuentas().getNivel() >= 2) {//GENERAR CUENTAS EXTRAS PARA MAYOR Y BALANCE Y ESTADO DE RESULTADO
                            if(daodetallestras.obtenerlista().isEmpty()){
                                dtra.setId(1);
                            }else{
                                dtra.setId(daodetallestras.obtenerlista().get(0).getId()+ 1);//---------------------------------------------
                            }
                            
                            daodetallestras.GuardarDetalleTransacciones(dtra);
                            if (dtra.getCuentas().getNivel() > 2) {
                                dtra.setCuentas(daoc.obtenerCuenta(dtra.getCuentas().getCpadre()));
                            } else {
                                dtra.getCuentas().setNivel(1);
                                System.out.println(dtra.getCuentas().getNivel());
                            }
                        }

                    }

                    json = "{\"mensaje\":\"" + "Registrado" + "\",\"envio\":\"" + "2" + "\"}";
                    out.print(json);
                }

            }
            despachador.forward(request, response);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Entidades.Cuentas;
import ModeloDao.DaoCuenta;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet(name = "ServletCuenta", urlPatterns = {"/ServletCuenta"})
public class ServletCuenta extends HttpServlet {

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

            RequestDispatcher despachador = null;
            String pagina = request.getServletPath();

            DaoCuenta c = new DaoCuenta();
            String primero = request.getParameter("primero");
            String segundo = request.getParameter("segundo");
            String padre = request.getParameter("padre");

            String codig = request.getParameter("codigo");//primera entrada
            int nivel = 0;
            int cantidad = 0;
            String json;
            Cuentas m = null;

            if ("si".equals(primero)) {//VALIDACION DEL CODIGO DE LAS CUENTAS

                DaoCuenta dao = new DaoCuenta();
                Cuentas cs = new Cuentas();
                String CM = "";

                if (codig.contains("R")) {//CUENTAS TIPOS R

                    CM = codig.substring(0, (codig.length() - 2));//CUENTA PADRE
                    cantidad = dao.ultimohijo(CM).size(); //CANTIDAD DE HIJOS DEL PADRE
                    m = c.obtenerCuenta(CM);
                    nivel = m.getNivel();

                    if (cantidad == 0) {
                        CM += " 01";
                    } else {

                        if (cantidad >= 9) {
                            CM = dao.ultimohijo(CM).get(dao.ultimohijo(CM).size() - 1).getCuenta();//codigo del ultimo hijo 11 09 para 11 10
                            CM = CM.substring(0, (CM.length() - 2)) + "" + (Integer.parseInt(CM.substring((CM.length() - 2), CM.length())) + 1);
                        } else {
                            CM = dao.ultimohijo(CM).get(dao.ultimohijo(CM).size() - 1).getCuenta();//codigo del ultimo hijo
                            CM = CM.substring(0, (CM.length() - 1)) + "" + (Integer.parseInt(CM.substring((CM.length() - 1), CM.length())) + 1);
                        }
                    }

                    json = "{\"nivel\":\"" + nivel + "\",\"cuenta\":\"" + m.getRcuenta() + "\",\"codigoC\":\"" + CM + "\"}";

                    out.print(json);

                } else {

                    if (codig.length() > 1) {

                        m = c.obtenerCuenta(codig);
                        nivel = m.getNivel();
                    }

                    cantidad = dao.ultimohijo(codig).size(); // CANTIDAD DE HIJOS DE LA CUENTA PADRE

                    //REGISTRAR CUENTA
                    // 1- CODIFICACION DE CODIGO
                    int longitud = codig.length();

                    if (longitud == 1) {// cuenta nivel 1 para nivel 2

                        if (cantidad == 0) {
                            CM += (codig + "1");
                        } else {
                            CM = dao.ultimohijo(codig).get(dao.ultimohijo(codig).size() - 1).getCuenta();//codigo del ultimo hijo
                            CM = String.valueOf(Integer.parseInt(String.valueOf(CM)) + 1);

                        }
                        json = "{\"nivel\":\"" + nivel + "\",\"cuenta\":\"" + "t" + "\",\"codigoC\":\"" + CM + "\"}";
                        out.print(json);
                    } else if (longitud >= 2) {//cuenta nivel 2 para nivel 3
                        if (cantidad == 0) {
                            CM += (codig + " 01");

                            json = "{\"nivel\":\"" + nivel + "\",\"cuenta\":\"" + m.getRcuenta() + "\",\"codigoC\":\"" + CM + "\"}";
                            out.print(json);

                        } else {

                            //validar que tenga hijos
                            if (cantidad >= 9) {
                                CM = dao.ultimohijo(codig).get(dao.ultimohijo(codig).size() - 1).getCuenta();//codigo del ultimo hijo 11 09 para 11 10

                                CM = CM.substring(0, (CM.length() - 2)) + "" + (Integer.parseInt(CM.substring((CM.length() - 2), CM.length())) + 1);

                            } else {
                                CM = dao.ultimohijo(codig).get(dao.ultimohijo(codig).size() - 1).getCuenta();//codigo del ultimo hijo
                                CM = CM.substring(0, (CM.length() - 1)) + "" + (Integer.parseInt(CM.substring((CM.length() - 1), CM.length())) + 1);

                            }
                            json = "{\"nivel\":\"" + nivel + "\",\"cuenta\":\"" + m.getRcuenta() + "\",\"codigoC\":\"" + CM + "\"}";
                            out.print(json);
                        }

                    }

                }

            } else if ("si".equals(segundo)) {//INGRESAR LAS CUENTAS A LA BASE DE DATOS

                String codigo = request.getParameter("codcuenta");// segunda entrada
                codigo = codigo.replace("R", "");
                String descripcion = request.getParameter("descuenta");
                String rcuenta = request.getParameter("rcuenta");
                String CuentaPadre = "";
                if (padre.contains("R")) {
                    CuentaPadre = padre.substring(0, padre.length() - 2);
                } else {
                    CuentaPadre = padre;
                }

                DaoCuenta dao = new DaoCuenta();
                Cuentas cuenta = new Cuentas();

                cuenta.setCuenta(codigo); //CODIGO  
                cuenta.setCpadre(CuentaPadre);//PADRE
                if (CuentaPadre.length() > 1) {
                    if (dao.obtenerCuenta(CuentaPadre).getRcuenta().equals("t")) {
                        cuenta.setRcuenta(dao.obtenerCuenta(CuentaPadre).getRcuenta());//CUENTA R
                    } else {
                        cuenta.setRcuenta(rcuenta);//CUENTA R
                    }
                } else {
                    cuenta.setRcuenta(rcuenta);//CUENTA R
                }

                cuenta.setNombre(descripcion);

                int saldo = Integer.parseInt(codigo.substring(0, 1));

                if (saldo == 1 || saldo == 4 || saldo == 7) {
                    cuenta.setSaldo("DEUDORA");
                    
                    if (cuenta.getRcuenta().equals("t")) {
                        cuenta.setSaldo("ACREEDORA");
                    }
                } else if (saldo == 2 || saldo == 3 || saldo == 5 || saldo == 8) {
                    cuenta.setSaldo("ACREEDORA");
                    if (cuenta.getRcuenta().equals("t")) {
                    cuenta.setSaldo("DEUDORA");
                    }
                } else {
                    cuenta.setSaldo("");
                }

                if (codigo.length() <= 2) {
                    cuenta.setNivel(2);         //NIVEL DE LAS CUENTAS

                    dao.GuardarCuentas(cuenta);

                } else {

                    cuenta.setNivel(dao.obtenerCuenta(CuentaPadre).getNivel() + 1);

                    //cuenta.setSaldo(dao.obtenerCuenta(CuentaPadre).getSaldo());
                    dao.GuardarCuentas(cuenta);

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

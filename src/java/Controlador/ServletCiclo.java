/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Entidades.Ciclos;
import ModeloDao.DaoCiclo;
import ModeloDao.DaoCierreContable2;
import ModeloDao.DaoDetalleTransaccion;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class ServletCiclo extends HttpServlet {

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
            String json = "";

            java.sql.Date inicio = java.sql.Date.valueOf(request.getParameter("inicio"));
            java.sql.Date fin = java.sql.Date.valueOf(request.getParameter("fin"));

            DaoCiclo daociclo = new DaoCiclo();
            Ciclos ciclo = new Ciclos();            

            if (daociclo.ListaCiclos1().isEmpty()) {
                ciclo.setIdciclo(1);
                ciclo.setInicio(inicio);
                ciclo.setFin(fin);
                ciclo.setCierre(Boolean.FALSE);
                ciclo.setInventariofinal(BigDecimal.ZERO);
                daociclo.GuardarCiclos(ciclo);

                /*PARTIDA DE INICIO*/
                /*DaoCierreContable2 daoCierr = new DaoCierreContable2(BigDecimal.ONE, null);
                daoCierr.partApertura_12();*/
                /*PARTIDA DE INICIO*/

                json = "{\"mensaje\":\"" + "Registrado" + "\",\"primero\":\"" + "CORRECTO" + "\"}";
                out.print(json);

            } else {
                ciclo = daociclo.ListaCiclos1().get(0);
                java.sql.Date fechaI = (java.sql.Date) daociclo.ListaCiclos1().get(0).getInicio();
                java.sql.Date fechaF = (java.sql.Date) daociclo.ListaCiclos1().get(0).getFin();

                if (fin.before(inicio)) {
                    json = "{\"mensaje\":\"" + "Fecha inicio mayor a fecha fin" + "\",\"primero\":\"" + "INCORRECTO" + "\"}";
                    out.print(json);
                } else {
                    if (inicio.before(fechaF)) {
                        json = "{\"mensaje\":\"" + "Fecha Inicio es Menor a  Fecha  Fin Ciclo Anterior" + "\",\"primero\":\"" + "INCORRECTO" + "\"}";
                        out.print(json);
                    } else {
                        ciclo.setIdciclo(daociclo.ListaCiclos1().get(0).getIdciclo() + 1);
                        ciclo.setInicio(inicio);
                        ciclo.setFin(fin);
                        ciclo.setCierre(Boolean.FALSE);
                        ciclo.setInventariofinal(BigDecimal.ZERO);
                        daociclo.GuardarCiclos(ciclo);

                        /*PARTIDA DE INICIO*/
                        DaoCierreContable2 daoCierr = new DaoCierreContable2(BigDecimal.ONE, null);
                        daoCierr.partApertura_12();
                        /*PARTIDA DE INICIO*/

                        json = "{\"mensaje\":\"" + "Registrado" + "\",\"primero\":\"" + "CORRECTO" + "\"}";
                        out.print(json);
                    }
                }
            }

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

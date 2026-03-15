/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Entidades.EstadoDeResultados;
import ModeloDao.DaoCiclos;
import ModeloDao.DaoCierreContable2;
import ModeloDao.DaoEstadoDeResultados;
import Reportes.GeneradorPDF;
import Reportes.GenerarPDF;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.swing.JFileChooser;
import javax.swing.JPanel;


public class ControladorCierreContable extends HttpServlet {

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
            if (pagina.equals("/calcEstResul.do")) {
                String invFin = request.getParameter("inventFin");//version
                BigDecimal inveFin = BigDecimal.valueOf(Double.parseDouble(invFin));//el inventario viene de la vista
                DaoCiclos daoCiclo = new DaoCiclos();
                EstadoDeResultados estResul = new EstadoDeResultados(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                        BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                        BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                        BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                        BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);

                DaoEstadoDeResultados daoEstResult = new DaoEstadoDeResultados();
                daoCiclo.modificarInventFin(inveFin);
                estResul = daoEstResult.llenarEstadoResult(estResul,daoCiclo.obteInventFin());
                request.getSession().setAttribute("estResul", estResul);
                despachador = request.getRequestDispatcher("VistaCierre.jsp");
                request.getRequestDispatcher("VistaCierre.jsp").forward(request, response);//dirigir a esta pag
            }else
            if (pagina.equals("/geneCierCont.do")) {
                //resguardando datos antes de ahcer el cierre
//                despachador = request.getRequestDispatcher("Apertura.jsp");
                
                DaoCiclos daoCiclo = new DaoCiclos();
                EstadoDeResultados estResul = (EstadoDeResultados) request.getSession().getAttribute("estResul");
                
//                DaoEstadoDeResultados daoEstResult = new DaoEstadoDeResultados();
//                estResul = daoEstResult.llenarEstadoResult(estResul,daoCiclo.obteInventFin());
                
                /*+++++++++++++++++++++++++++++++++CREACION DEL ESTADO DE RESULTADOS+++++++++++++++++++++++++++++++++*/
                System.out.println("----------------------------------------------------------------------------------");

                ServletContext servletContext = request.getSession().getServletContext();

                String direCarpetPDF = servletContext.getRealPath("/Reportes");//direccion real del reporte 
                String direccionImagen = servletContext.getRealPath("/Imagenes/LOGO CONTABLES.png");//direccion real del reporte 

                GenerarPDF gp = new GenerarPDF();
                Calendar c1 = Calendar.getInstance();
                String direccionCarpetaPDF = direCarpetPDF.replace("\\build", "");
                /**
                 * ********CREAR PDF ESTADO DE RESULTADOS**************
                 */
                String direccionPDF_ER = direccionCarpetaPDF + "\\ESTADO DE RESULTADOS " + c1.get(Calendar.YEAR) + ".pdf";
                gp.generarPDF_EstResul(direccionImagen, direccionPDF_ER, daoCiclo.obteInventFin());
                
                String escrit = System.getProperty("user.home");
                escrit = escrit+"/desktop";
                File direct = new File(escrit+"/INFORMES");
                if (!direct.exists()) {
                    if (direct.mkdirs()) {
                        System.out.println("Directorio creado");
                    } else {
                        System.out.println("Error al crear directorio");
                    }
                }
                
                String home = System.getProperty("user.home");
                home = home+"/desktop";
                File directorio = new File(home+"/INFORMES/ESTADOS DE RESULTADOS");
                if (!directorio.exists()) {
                    if (directorio.mkdirs()) {
                        System.out.println("Directorio creado");
                    } else {
                        System.out.println("Error al crear directorio");
                    }
                }
                home = home+ "/INFORMES/ESTADOS DE RESULTADOS/ESTADO DE RESULTADOS " + c1.get(Calendar.YEAR) + ".pdf";
                gp.generarPDF_EstResul(direccionImagen, home, daoCiclo.obteInventFin());

                /*++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++*/         

                
                /*-------------------------------------------------------------------------------------------------*/
                
                /**
                 * ************************-PARTIDAS DE AJUSTE-*******************************************
                 */ 
                DaoCierreContable2 daoCierre = new DaoCierreContable2(daoCiclo.obteInventFin(), estResul);
              
                daoCierre.liquidacionIva_P1();
                daoCierre.liqu_RebaYDevSVent_P2();
                daoCierre.liqu_GastSComp_P3();
                daoCierre.liqu_RebaYDevSComp_P4();
                daoCierre.liqu_InveInic_P5();
                daoCierre.aperNuevInve_P6();
                daoCierre.liqu_Compras_P7();
                daoCierre.det_ImpPorPaga_P8();
                daoCierre.liqu_Compras_P9();
                daoCierre.calc_UtilEjer_P10();
                
                /** 
                 * ************************-PARTIDAS DE AJUSTE-*******************************************
                 */
                /**
                 * ********CREAR PDF BALANCE GENERAL**************
                 */
                String direccionPDF_BG = direccionCarpetaPDF + "\\BALANCE GENERAL " + c1.get(Calendar.YEAR) + ".pdf";
                gp.generarPDF_BalanceGeneral(direccionImagen, direccionPDF_BG);
                String home2 = System.getProperty("user.home");
                home2 = home2+"/desktop";
                File directorio2 = new File(home2+"/INFORMES/BALANCE GENERAL");
                if (!directorio2.exists()) {
                    if (directorio2.mkdirs()) {
                        System.out.println("Directorio creado");
                    } else {
                        System.out.println("Error al crear directorio");
                    }
                }
                home2 = home2+ "/INFORMES/BALANCE GENERAL/BALANCE GENERAL " + c1.get(Calendar.YEAR) + ".pdf";
                gp.generarPDF_BalanceGeneral(direccionImagen, home2);

                daoCierre.cierrEjercicio_P11();//PARTIDA DE CIERRE
                daoCiclo.modificarEstadoCierre();//CAMBIANDO EL ESTADO DEL CICLO
                /*-------------------- PARA ABRIR LOS DOCUMENTOS PDF -----------------------------------*/
                try {
                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + direccionPDF_ER);//para abrir el PDF
                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + direccionPDF_BG);//para abrir el PDF
//                    Desktop.getDesktop().open(fichero);
                } catch (IOException ex) {
                    Logger.getLogger(GeneradorPDF.class.getName()).log(Level.SEVERE, null, ex);
                }
                despachador = request.getRequestDispatcher("Apertura.jsp");
                request.getRequestDispatcher("Apertura.jsp").forward(request, response);//dirigir a esta pag
//                request.getRequestDispatcher("Apertura.jsp").forward(request, response);//dirigir a esta pag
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

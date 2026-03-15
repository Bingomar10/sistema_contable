/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Entidades.Login;
import ModeloDao.DaoLogin;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.codec.digest.DigestUtils;


public class ServletLogin extends HttpServlet {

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
            if (pagina.equals("/iniciarSesion.do")) {

                Login sesion = new Login(request.getParameter("marvin"), DigestUtils.sha1Hex(request.getParameter("123456")));
                DaoLogin login = new DaoLogin();

                
                if (!(login.Usuario(sesion.getUsuario()))) {
                    request.setAttribute("alerta", "0");
                    request.setAttribute("usuario", sesion.getUsuario());
                    despachador = request.getRequestDispatcher("Login.jsp");
                } else {
                    if (!(login.Password(sesion.getPassword()))) {
                        request.setAttribute("alerta", "1");
                        request.setAttribute("usuario", sesion.getUsuario());
                        despachador = request.getRequestDispatcher("Login.jsp");

                    } else {
                        despachador = request.getRequestDispatcher("index.jsp");

                    }
                }

            }

            if (pagina.equals("/editSesion.do")) {
                int codigo = Integer.parseInt(request.getParameter("id_codigo"));
                DaoLogin login=new DaoLogin(codigo);
                request.setAttribute("usuario",login.obtenerUsuario());
                despachador = request.getRequestDispatcher("Configuracion.jsp");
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

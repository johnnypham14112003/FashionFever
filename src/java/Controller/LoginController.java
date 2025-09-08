package Controller;

//import package
import DAO.*;
import Object.*;

//import java
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.IOException;
import java.io.PrintWriter;

//import default servlet
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Admin
 */
@WebServlet(name = "LoginController", urlPatterns = {"/login"})
public class LoginController extends HttpServlet {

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
            userDAO userMethod = new userDAO();
            String action = request.getParameter("action");
            String userNAME = request.getParameter("user_name");
            String userPASSWORD = request.getParameter("pass_word");
            //User NguoiDung = userMethod.getUser("", userNAME, userPASSWORD);
            User NguoiDung = userMethod.getUser("", "adminHoang", "12345");
            //=================================[ Session ]=================================
            
            HttpSession session = request.getSession(false);
            if (action == null || action.equals("login")) {
                if (NguoiDung == null) {
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                } else {
                    String id = NguoiDung.getUserID();
                    String name = NguoiDung.getFullname();
                    if (NguoiDung.getUserROLE().equalsIgnoreCase("admin")) {
                        name = "Admin";
                    }
                    session.setAttribute("User", NguoiDung);
                    session.setAttribute("fullname", name);
                    request.getRequestDispatcher("home").forward(request, response);
                }
            } else if (action.equals("logout")) {
                session.removeAttribute("User");
                response.sendRedirect("main");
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

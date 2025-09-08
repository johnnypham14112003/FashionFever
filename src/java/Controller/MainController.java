package Controller;

//import package
import DAO.orderDAO;
import DAO.productDAO;
import Object.*;

//import java
import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import java.io.PrintWriter;

//import default servlet
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "MainController", urlPatterns = {"/main"})
public class MainController extends HttpServlet {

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
            //Declare
            String action = request.getParameter("action");
            String ImagesLocation = "imgs/Products/";
            orderDAO orderMethod = new orderDAO();
            productDAO productMethod = new productDAO();

            //=================================[ Manage ]=================================
            if (action == null || action.equals("home")) {
                List<Product> listProduct = productMethod.getProductList("");
                List<Brand> listBrand = productMethod.getBrandList();
                request.setAttribute("listPro", listProduct);
                request.setAttribute("listBra", listBrand);
                request.getRequestDispatcher("/views/Home.jsp").forward(request, response);
            } else if (action.equals("")) {
                
            } else if (action.equals("")) {
                
            } else if (action.equals("")) {
                
            } else if (action.equals("")) {
                
            } else if (action.equals("")) {
                
            } else if (action.equals("")) {
                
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
        protected void doGet
        (HttpServletRequest request, HttpServletResponse response)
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
        protected void doPost
        (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            processRequest(request, response);
        }

        /**
         * Returns a short description of the servlet.
         *
         * @return a String containing servlet description
         */
        @Override
        public String getServletInfo
        
            () {
        return "Short description";
        }// </editor-fold>

    }

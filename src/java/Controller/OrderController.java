package Controller;

//import package
import DAO.*;
import Object.*;
import Object.OrderDetail;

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

/**
 *
 * @author Admin
 */
@WebServlet(name = "OrderController", urlPatterns = {"/order"})
public class OrderController extends HttpServlet {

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
            orderDAO orderMethod = new orderDAO();
            productDAO productMethod = new productDAO();
            userDAO userMethod = new userDAO();

            //=================================[ Manage ]=================================
            if (action == null || action.equals("orderList")) {
                //Declare
                List<Order> OrdNew = orderMethod.getOrderList("", "Pending");
                List<Order> OrdPrepared = orderMethod.getOrderList("", "Prepared");
                List<Order> OrdShip = orderMethod.getOrderList("", "Shipping");
                List<Order> OrdComplete = orderMethod.getOrderList("", "Completed");

                request.setAttribute("NewOrders", OrdNew);
                request.setAttribute("PreparedOrders", OrdPrepared);
                request.setAttribute("ShippingOrders", OrdShip);
                request.setAttribute("CompletedOrders", OrdComplete);
                request.getRequestDispatcher("/views/Order.jsp").forward(request, response);

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("pay")) {
                /*    String productID = request.getParameter("product_id");
                // Kiểm tra xem sản phẩm có hợp lệ không
                if (productID != null && !productID.isEmpty()) {
                    // Thêm sản phẩm vào giỏ hàng
                    addToCart(productID, request);
                }

                // Chuyển hướng trở lại trang chủ
                response.sendRedirect(request.getContextPath());


                 private void addToCart(String productId, HttpServletRequest request) {
        HttpSession session = request.getSession(true);

        // Lấy giỏ hàng từ session hoặc tạo mới nếu chưa có
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        // Thêm sản phẩm vào giỏ hàng
        cart.addProduct(productId);
    }
                 */
                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("updateOrder")) {
                String orderID = request.getParameter("ID_o");
                String orderSTATUS = request.getParameter("STATUS_o");

                //Create java object with sql data
                Order DonHang = orderMethod.getOrder(orderID);

                //Update status
                DonHang.setStatus(orderSTATUS);
                orderMethod.updateOrder(DonHang);

                //Reload order List
                response.sendRedirect("order");

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("viewOrder")) {
                String orderId = request.getParameter("ID_o");
                String userId = request.getParameter("ID_u");

                //query object with id got from clicked button edit
                Order DonHang = orderMethod.getOrder(orderId);
                List<OrderDetail> ListSanPhamDat = orderMethod.getOrderDetailList(orderId);
                User KhachHang = userMethod.getUser(userId,"","");
                List<Brand> ListHangHieu = productMethod.getBrandList();
                System.out.println(ListSanPhamDat);
                List<Product> ListSanPham = new ArrayList<>();
                for(OrderDetail each : ListSanPhamDat){
                    ListSanPham.add( productMethod.getProduct(each.getProductID()));
                }
                
                request.setAttribute("object_o", DonHang);
                request.setAttribute("ProductList_o", ListSanPhamDat);
                request.setAttribute("ProductList", ListSanPham);
                request.setAttribute("BrandList", ListHangHieu);
                request.setAttribute("object_u", KhachHang);
                request.getRequestDispatcher("/views/orderDetail.jsp").forward(request, response);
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

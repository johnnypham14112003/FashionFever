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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

//import default servlet
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@WebServlet(name = "ProductController", urlPatterns = {"/manage"})
public class ProductController extends HttpServlet {

    //Global declare
    private static final List<String> IMAGE_EXTENSIONS = Arrays.asList(".jpg", ".png", ".jpeg");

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
            //========================================================================
            //Declare
            String action = request.getParameter("action");
            String ImagesLocation = "imgs/Products/";
            orderDAO orderMethod = new orderDAO();
            productDAO productMethod = new productDAO();
            
            //=================================[ Manage ]=================================
            if (action == null || action.equals("list")) {
                //Declare
                List<Product> listProduct = productMethod.getProductList("");
                List<Brand> listBrand = productMethod.getBrandList();
                int productN = productMethod.countAll("number", "products");
                int userN = productMethod.countAll("number", "users");
                int orderN = productMethod.countAll("number", "orders");
                
                //Set var = value
                request.setAttribute("productN", productN);
                request.setAttribute("userN", userN);
                request.setAttribute("orderN", orderN);
                request.setAttribute("ProList", listProduct);
                request.setAttribute("BraList", listBrand);
                request.getRequestDispatcher("/views/Manage.jsp").forward(request, response);

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("viewDetail")) {
                String productID = request.getParameter("proID");

                //Create product with id got from click edit
                Product SanPham = productMethod.getProduct(productID);

                //set parameter with product remembered and change action
                request.setAttribute("object", SanPham);
                request.getRequestDispatcher("/views/productDetail.jsp").forward(request, response);

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("edit")) {
                String productID = request.getParameter("proID");

                //Create product with id got from click edit
                Product SanPham = productMethod.getProduct(productID);

                //set parameter with product remembered and change action
                request.setAttribute("object", SanPham);
                request.setAttribute("action", "update");
                request.getRequestDispatcher("/views/productEdit.jsp").forward(request, response);

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("create")) {
                List<Brand> listB = productMethod.getBrandList();

                //Auto generate id not exist
                int autoID = 0;
                int loadedID = productMethod.loadHighestProductId();
                if (autoID < loadedID) {
                    autoID = loadedID;
                    autoID++;
                } else {
                    autoID++;
                }
                String currentId = String.valueOf(autoID);
                if (currentId.length() < 9) {
                    int missingLength = 9 - currentId.length();
                    for (int i = 1; i <= missingLength; i++) {
                        currentId = "0" + currentId;
                    }
                }
                String productID = "P" + currentId;

                request.setAttribute("newID", productID);
                request.setAttribute("BraList", listB);
                request.setAttribute("action", "insert");
                request.getRequestDispatcher("/views/productEdit.jsp").forward(request, response);

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("insert")) {

                String productID = request.getParameter("newID");
                String productNAME = request.getParameter("proNAME");
                String description = request.getParameter("descript");
                int amountSold = 0, amountLeft = 0;
                double unitPrice = 0;
                try {
                    amountSold = Integer.parseInt(request.getParameter("soldNum"));
                    amountLeft = Integer.parseInt(request.getParameter("availNum"));
                    unitPrice = Double.parseDouble(request.getParameter("perPrice"));
                } catch (NumberFormatException ex) {
                    System.out.println("Convert number error of action=insert " + ex);
                }
                String brandID = request.getParameter("braID");

                //______________ Images Logic ______________
                //get img from web
                List<Part> imageList = new ArrayList<>();
                for (Part part : request.getParts()) {
                    String fileName = part.getSubmittedFileName();
                    if (fileName != null && fileName.lastIndexOf(".") != -1) {
                        if (IMAGE_EXTENSIONS.contains(fileName.substring(fileName.lastIndexOf(".")))) {
                            imageList.add(part);
                        }
                    }
                }
                //Counter
                int imageCounter = 1;
                //Set name and url for each image
                for (Part image : imageList) {
                    String imageID = productID + "_" + imageCounter;
                    String imageUrl = ImagesLocation + imageID + ".jpg";
                    imageCounter++;

                    //save image to hard driveB
                    saveFile(image, imageUrl);
                    //insert url information to database
                    productMethod.insertImage(imageID, imageUrl, productID);
                }
                //______________________________________

                List<String> imageUrl = productMethod.getImageUrls(productID);
                String origin = request.getParameter("origin");

                //create DTO and insert to database
                Product SanPham = new Product(productID, productNAME, description, amountSold, amountLeft, brandID, imageUrl, unitPrice, origin);
                productMethod.insert(SanPham);

                request.setAttribute("object", SanPham);
                request.getRequestDispatcher("/views/productDetails.jsp").forward(request, response);

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("delete")) {
                String productID = request.getParameter("Pid");
                if (productMethod.deleteImage("ALL", productID) == true) {
                    if (orderMethod.deleteOrderDetail(productID, "") == true) {
                        productMethod.delete(productID);
                    }
                }

                //Reload list after delete
                List<Product> listP = productMethod.getProductList("");
                request.setAttribute("ProList", listP);
                request.getRequestDispatcher("/views/Manage.jsp").forward(request, response);

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("update")) {
                //Declare
                Product SanPhamMoi = new Product();
                String productID = request.getParameter("Pid");
                Product SanPhamCu = productMethod.getProduct(productID);
                List<String> urlOld = productMethod.getImageUrls(productID);

                //Set value for SanPhamMoi
                SanPhamMoi.setProductNAME(request.getParameter("proNAME"));
                SanPhamMoi.setDescription(request.getParameter("descript"));
                int amountSold = 0, amountLeft = 0;
                double unitPrice = 0;
                try {
                    SanPhamMoi.setAmountSold(Integer.parseInt(request.getParameter("soldNum")));
                    SanPhamMoi.setAmountLeft(Integer.parseInt(request.getParameter("availNum")));
                    SanPhamMoi.setUnitPrice(Double.parseDouble(request.getParameter("perPrice")));
                } catch (NumberFormatException ex) {
                    System.out.println("Convert number error of action=insert " + ex);
                }
                SanPhamMoi.setBrandID(request.getParameter("braID"));

                //______________ Images Logic ______________
                List<String> imgDB = productMethod.getImageUrls(productID);
                List<String> imgNew = new ArrayList<>(imgDB);

                //get img from web
                List<Part> imageList = new ArrayList<>();
                for (Part part : request.getParts()) {
                    String fileName = part.getSubmittedFileName();
                    if (fileName != null && fileName.lastIndexOf(".") != -1) {
                        if (IMAGE_EXTENSIONS.contains(fileName.substring(fileName.lastIndexOf(".")))) {
                            imageList.add(part);
                        }
                    }
                }
                //Count if exist in DB
                int maxImageCout = 1;
                for (String imgURL : imgDB) {
                    int index = imgURL.lastIndexOf("_");
                    if (index != -1) {
                        String count_inURL = imgURL.substring(index + 1, imgURL.lastIndexOf("."));
                        int counted = Integer.parseInt(count_inURL);
                        if (counted >= maxImageCout) {
                            maxImageCout = counted + 1;
                        }
                    }
                }

                //Set name and url for each image
                for (Part image : imageList) {
                    String imageID = productID + "_" + maxImageCout;
                    String imageUrl = ImagesLocation + imageID + ".jpg";
                    maxImageCout++;

                    //save image to hard driveB
                    saveFile(image, imageUrl);

                    if (!imgNew.contains(imageUrl)) {
                        //insert url information to database
                        productMethod.insertImage(imageID, imageUrl, productID);
                    }

                }
                //______________________________________

                SanPhamMoi.setImageUrl(productMethod.getImageUrls(productID));
                SanPhamMoi.setOrigin(request.getParameter("origin"));

                //Start working
                request.setAttribute("object", SanPhamMoi);
                request.getRequestDispatcher("studentdetails.jsp").forward(request, response);

                //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            } else if (action.equals("search")) {
            }
        }
    }

    private void saveFile(Part image, String imageUrl) {
        //String absolutePath = getServletContext().getRealPath(filePath);
        try {
            Path fileLocation = Paths.get(imageUrl);
            Files.createDirectories(fileLocation.getParent()); //create parent file if not exist

            //Copy data from parameter to filePath location
            Files.copy(image.getInputStream(), fileLocation, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Image saved to disk: " + fileLocation);
        } catch (IOException e) {
            System.out.println("Failed to save image to disk: " + e.getMessage());
        }
    }

    private void deleteFile(String filePath) {
        //String absolutePath = getServletContext().getRealPath(filePath);
        Path path = Paths.get(filePath);

        try {
            Files.delete(path);
            System.out.println("File deleted!");
        } catch (IOException e) {
            System.out.println("File delete failed! " + e.getMessage());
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

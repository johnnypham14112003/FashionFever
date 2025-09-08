<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <!-- Template -->
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="shortcut icon" href="imgs/Template/favicon.png" type="img/png">
        <title>Fashion Fever</title>
    </head>
    <body>
        <header>
            <nav>
                <menu>
                    <li><a href="manage">Manage Product</a>
                        <ul>
                            <li><a href="manage?action=list">Product List</a></li>
                            <li><a href="manage?action=create">Create New</a></li>
                        </ul>
                    </li>
                    <li><a href="user"></a>Manage User</li>
                    <li><a href="order">Manage Order</a></li>
                    <li><a href="">Logout</a></li>
                </menu>
            </nav>
        </header>
        <!--------------------------------------------------------------------------->
        <main>
            <table>
                <tr>    <th>Customer Name:</th>  <td>${object_u.fullname}</td>   </tr>
                <tr>    <th>Address:</th>        <td>${object_u.address}</td>    </tr>
                <tr>    <th>Phone Number:</th>   <td>${object_u.phone}</td>      </tr>
            </table>
            <!--------------------------------------------------------------------------->
            <table>
                <tr>    <th>Order ID:</th>       <td>${object_o.orderID}</td>    </tr>
                <tr>    <th>Note:</th>           <td>${object_o.note}</td>       </tr>
                <tr>    <th>Order Date:</th>     <td>${object_o.orderDATE}</td>  </tr>
                <tr>    <th>Order Status:</th>   <td>${object_o.status}</td>     </tr>
                <tr>    <th>Total:</th>          <td>${object_o.total}</td>      </tr>
            </table>
            <!--------------------------------------------------------------------------->
            <table>
                <tr><th>ID</th><th>Name</th><th>Brand</th><th>Origin</th><th>Quantity</th><th>Unit Price</th><th>Subtotal</th></tr>

                <c:forEach var="OrderDetail" items="${ProductList_o}">
                    <tr>
                        <td>${OrderDetail.productID}</td>                               <!-- ID -->

                        <c:forEach var="Product" items="${ProductList}">
                            <c:if test="${OrderDetail.productID eq Product.productID}">
                                <td>${Product.productNAME}</td>                         <!-- Name -->

                                <c:forEach var="Brand" items="${BrandList}">
                                    <c:if test="${Product.brandID eq Brand.brandID}">
                                        <td>${Brand.brandNAME}</td>                     <!-- Brand -->
                                    </c:if>
                                </c:forEach>

                                <td>${Product.origin}</td>                              <!-- Origin -->
                                <td>${OrderDetail.quantity}</td>                        <!-- Quantity -->
                                <td>${Product.unitPrice}</td>                           <!-- Unit Price -->
                            </c:if>
                        </c:forEach>

                        <td>${OrderDetail.subtotal}</td>                                <!-- Subtotal -->
                    </tr>
                </c:forEach>
            </table>
        </main>

    </body>

</html>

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

        <!-- CSS -->
        <link rel="stylesheet" href="css/Font-awesome.css">
        <link rel="stylesheet" href="css/order.css">

        <!-- JS -->
        <script src="js/order.js" defer></script>
    </head>
    <body>
        <header>
            <jsp:include page="extends/menu.jsp"></jsp:include>
        </header>

        <main>
            <div>
                <menu id="Ord_tabs">
                    <li id="order" class="tab" onclick="showOrder('order-content','order')">New Order</li>
                    <li id="prepared" class="tab" onclick="showOrder('ready-content','prepared')">Prepared</li>
                    <li id="delivery" class="tab" onclick="showOrder('delivery-content', 'delivery')">Delivery</li>
                    <li id="history" class="tab" onclick="showOrder('history-content', 'history')">History</li>
                </menu>
            </div>

            <div>
                <div id="order-content" class="tab-content">
                    <table class="list-product">
                        <tr><th>Order ID</th><th>User ID</th><th>Order Date</th><th>Total</th></tr>
                                <c:forEach var="orderObj" items="${NewOrders}">
                            <tr class="product">
                                <td>${orderObj.orderID}</td>
                                <td>${orderObj.userID}</td>
                                <td>${orderObj.orderDATE}</td>
                                <td>${orderObj.total}</td>
                                <td>
                                    <form action="order" method='post'>
                                        <input type=hidden name="action" value="viewOrder">
                                        <input type=hidden name="ID_o" value="${orderObj.orderID}">
                                        <input type=hidden name="ID_u" value="${orderObj.userID}">
                                        <input type=submit value="View Order">
                                    </form>
                                </td>
                                <td>
                                    <form action="order" method='post'>
                                        <input type=hidden name="action" value="updateOrder">
                                        <input type=hidden name="ID_o" value="${orderObj.orderID}">
                                        <input type=hidden name="STATUS_o" value="Prepared">
                                        <input type=submit value="Prepared">
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </table>
                </div>

                <!-- ==================================================================== -->

                <div id="ready-content" class="tab-content">
                    <table class="list-product">
                        <tr><th>Order ID</th><th>User ID</th><th>Order Date</th><th>Total</th></tr>
                                <c:forEach var="orderObj" items="${PreparedOrders}">
                            <tr class="product">
                                <td>${orderObj.orderID}</td>
                                <td>${orderObj.userID}</td>
                                <td>${orderObj.orderDATE}</td>
                                <td>${orderObj.total}</td>
                                <td>
                                    <form action="order" method='post'>
                                        <input type=hidden name="action" value="viewOrder">
                                        <input type=hidden name="ID_o" value="${orderObj.orderID}">
                                        <input type=hidden name="ID_u" value="${orderObj.userID}">
                                        <input type=submit value="View Order">
                                    </form>
                                </td>
                                <td>
                                    <form action="order" method='post'>
                                        <input type=hidden name="action" value="updateOrder">
                                        <input type=hidden name="ID_o" value="${orderObj.orderID}">
                                        <input type=hidden name="STATUS_o" value="Shipping">
                                        <input type=submit value="To Delivery">
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </table>
                </div>

                <!-- ==================================================================== -->

                <div id="delivery-content" class="tab-content">
                    <table class="list-product">
                        <tr><th>Order ID</th><th>User ID</th><th>Order Date</th><th>Total</th></tr>
                                <c:forEach var="orderObj" items="${ShippingOrders}">
                            <tr class="product">
                                <td>${orderObj.orderID}</td>
                                <td>${orderObj.userID}</td>
                                <td>${orderObj.orderDATE}</td>
                                <td>${orderObj.total}</td>
                                <td>
                                    <form action="order" method='post'>
                                        <input type=hidden name="action" value="viewOrder">
                                        <input type=hidden name="ID_o" value="${orderObj.orderID}">
                                        <input type=hidden name="ID_u" value="${orderObj.userID}">
                                        <input type=submit value="View Order">
                                    </form>
                                </td>
                                <td>
                                    <form action="order" method='post'>
                                        <input type=hidden name="action" value="updateOrder">
                                        <input type=hidden name="ID_o" value="${orderObj.orderID}">
                                        <input type=hidden name="STATUS_o" value="Completed">
                                        <input type=submit value="Done">
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </table>
                </div>

                <!-- ==================================================================== -->

                <div id="history-content" class="tab-content">
                    <table class="list-product">
                        <tr><th>Order ID</th><th>User ID</th><th>Order Date</th><th>Total</th></tr>
                                <c:forEach var="orderObj" items="${CompletedOrders}">
                            <tr class="product">
                                <td>${orderObj.orderID}</td>
                                <td>${orderObj.userID}</td>
                                <td>${orderObj.orderDATE}</td>
                                <td>${orderObj.total}</td>
                                <td>
                                    <form action="order" method='post'>
                                        <input type=hidden name="action" value="viewOrder">
                                        <input type=hidden name="ID_o" value="${orderObj.orderID}">
                                        <input type=hidden name="ID_u" value="${orderObj.userID}">
                                        <input type=submit value="View Order">
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </table>
                </div>

            </div>
        </main>

        <footer>
            <!--contact-->
        </footer>


    </body>
</html>

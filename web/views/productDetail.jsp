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
        <link rel="stylesheet" href="">
    </head>
    <body>
        <header>
            <jsp:include page="extends/menu.jsp"></jsp:include>
        </header>

        <main>
            <table>
                <tr><td>Name</td><td>${requestScope.object.productNAME}</td></tr>
                <tr><td>Price</td><td>${requestScope.object.unitPrice}</td></tr>
                <tr><td>Brand</td><td>${requestScope.object.brandID}</td></tr>		 
            </table>

            <form action="manage">
                <input type=hidden name="id" value="${requestScope.object.productID}">
                <input type=hidden name="action" value="edit">
                <input type=submit value="Edit">
            </form>
        </main>
    </body>
</html>

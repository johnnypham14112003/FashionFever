<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>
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
            <input type="checkbox" id="sidebar-toggle">
            <div>
                <section>
                    <c:forEach var="object" items="${ProList}">
                        <div>
                            <a href="manage?action=viewDetail&Pid=${object.productID}">
                                <div>
                                    <img src="${object.imageUrl[0]}" alt="">
                                </div>
                                <div>${object.productNAME} -
                                    <c:forEach var="brand" items="${BraList}">
                                        <c:if test="${object.brandID eq brand.brandID}">
                                            ${brand.brandNAME}
                                        </c:if>
                                    </c:forEach>
                                </div>
                                <div>${object.unitPrice}</div>
                            </a>

                            <form action="manage" method='post'>
                                <input type=hidden name="action" value="delete">
                                <input type=submit value="Delete">
                            </form>
                        </div>
                    </c:forEach>
                </section>

                <section>
                    <form action="manage" method="get">
                        <ul>
                            <li>
                            </li>
                            <input type=hidden name="action" value="search">
                            <input type=submit value="Search">
                        </ul>
                    </form>
                </section>
            </div>
        </main>
    </body>

</html>
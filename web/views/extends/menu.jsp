<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%-- ONLY INCLUDE FOR ADMIN --%>
<div class="sidebar">
    <div class="sidebar-header">
        <h3 class="brand">
            <img src="imgs/Template/logo_transparent.png" alt="logo">
            <span>Fashion Fever</span>
        </h3> 
        <label for="sidebar-toggle" class="ti-menu-alt"></label>
    </div>

    <div class="sidebar-menu">
        <ul>
            <li><a href="manage"><span>Manage Product</span></a>
                <ul>
                    <li><a href="manage?action=list"><span>Product List</span></a></li>
                    <li><a href="manage?action=create"><span>Create New</span></a></li>
                </ul>
            </li>
            <li><a href="user">
                    <span class="ti-user"></span>
                    <span>Manage User</span>
                </a></li>

            <li><a href="order">
                    <span class="ti-check-box"></span>
                    <span>Manage Order</span>
                </a></li>
        </ul>
        <div>
            <p><b>Hello, ADMIN</b></p>
            <form action="login" method="post">
                <input type="hidden" name="action" value="logout">
                <input type="submit" value="Logout">
            </form>
        </div>
    </div>
</div>


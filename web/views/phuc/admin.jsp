<%-- 
    Document   : admin
    Created on : Jul 19, 2023, 12:54:27 PM
    Author     : Admin
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width,initial-scale=1,maximum-scale=1">
        <title>Fashion Fever</title>
        <link rel="shortcut icon" href="images/logo.png">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/gh/lykmapipo/themify-icons@0.1.2/css/themify-icons.css">
        <link rel="stylesheet" href="css/admin.css">
    </head>
    <body>

        <input type="checkbox" id="sidebar-toggle">
        <div class="sidebar">
            <div class="sidebar-header">
                <h3 class="brand">
                    <img src="" alt="">
                    <span>Fashion Fever</span>
                </h3> 
                <label for="sidebar-toggle" class="ti-menu-alt"></label>
            </div>

            <div class="sidebar-menu">
                <ul>
                    <li>
                        <a href="home">
                            <span class="ti-home"></span>
                            <span>Home</span>
                        </a>
                    </li>
                    <li>
                        <a href="admin">
                            <span class="ti-briefcase"></span>
                            <span>Products</span>
                        </a>
                    </li>
                    <li>
                        <a href="">
                            <span class="ti-user"></span>
                            <span>Users</span>
                        </a>
                    </li>
                    <li>
                        <a href="">
                            <span class="ti-check-box"></span>
                            <span>Orders</span>
                        </a>
                    </li>

                </ul>
            </div>
        </div>


        <div class="main-content">

            <header>
                <div class="search-wrapper">
                    <span class="ti-search"></span>
                    <input type="search" placeholder="Search">
                </div>

            </header>

            <main>

                <h2 class="dash-title">Overview</h2>

                <div class="dash-cards">
                    <div class="card-single">
                        <div class="card-body">
                            <span class="ti-money"></span>
                            <div>
                                <h5>Revenue</h5>
                                <h4>$${revenue}</h4>
                            </div>
                        </div>
                        <div class="card-footer">
                            <a href="">View all</a>
                        </div>
                    </div>

                    <div class="card-single">
                        <div class="card-body">
                            <span class="ti-user"></span>
                            <div>
                                <h5>Users</h5>
                                <h4>${no_user}</h4>
                            </div>
                        </div>
                        <div class="card-footer">
                            <a href="">View all</a>
                        </div>
                    </div>

                    <div class="card-single">
                        <div class="card-body">
                            <span class="ti-check-box"></span>
                            <div>
                                <h5>Orders</h5>
                                <h4>${no_order}</h4>
                            </div>
                        </div>
                        <div class="card-footer">
                            <a href="">View all</a>
                        </div>
                    </div>
                </div>


                <section class="recent">
                    <div class="activity-grid">
                        <div class="activity-card">
                             <h3 style="display: flex; justify-content: space-between;">
                Product Manage
                <button id="addButton" style="background-color: green; color: white;">Add New Product</button>
            </h3>
                            <div class="table-responsive">
                                <table>
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Name</th>
                                            <th>Image</th>
                                            <th>Brand</th>
                                            <th>Price</th>
                                            <th>Actions</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                    <c:forEach items="${Products}" var="o">
                                        <tr>
                                            <td>${o.id}</td>
                                            <td>${o.name}</td>
                                            <td><img src="${o.imageUrl[0]}" style="width: 80px" style="height:80px"></td>
                                            <td>${o.brandname}</td>
                                            <td>$${o.price}</td>
                                            <td>
                                                <button id="updatebutton">Update</button>
                                                <button id="removebutton">Remove</button>
                                            </td> 
                                        </tr>
                                    </c:forEach>
                                        
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </section>

            </main>

        </div>

    </body>
</html>

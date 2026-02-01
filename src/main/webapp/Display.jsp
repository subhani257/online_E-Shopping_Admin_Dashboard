<%@ page import="java.util.*, online_eshopping.ProductModel" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">

    <meta charset="UTF-8">
    <title>Product Table</title>
    <style>
        body {
            font-family: 'Arial', sans-serif;
            background-color: #f4f7fa;
            margin: 0;
            padding: 20px;
        }

        h2 {
            color: #333;
            text-align: center;
            margin-bottom: 20px;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
            background-color: #fff;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }

        .search-bar {
            text-align: center;
            margin-bottom: 20px;
        }

        .search-bar input {
            padding: 10px;
            font-size: 14px;
            width: 60%;
            max-width: 400px;
            margin-right: 10px;
        }

        .search-bar button {
            padding: 10px;
            font-size: 14px;
            cursor: pointer;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
        }
        
        .home-button {
    background-color: #4CAF50;
    color: white;
    padding: 15px 20px;
    font-size: 16px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    margin-top: 20px;
    transition: background-color 0.3s ease;
}

.home-button:hover {
    background-color: #45a049;
}

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background-color: #ffffff;
        }

        th, td {
            padding: 12px 15px;
            text-align: left;
            border-bottom: 1px solid #e1e1e1;
        }

        th {
            background-color: #3faffa;
            color: white;
            font-size: 16px;
            position: sticky;
            top: 0;
            z-index: 1;
        }

        td {
            font-size: 14px;
            color: #555;
        }

        tr:hover {
            background-color: #f1f1f1;
        }

        button {
            padding: 8px 16px;
            font-size: 14px;
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s;
        }

        button:hover {
            background-color: #218838;
        }

        .add-product-btn {
            display: block;
            text-align: right;
            margin-bottom: 20px;
        }

        .action-btns {
            display: flex;
            gap: 10px;
        }

        .action-btns a, .action-btns form button {
            padding: 6px 12px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
            text-decoration: none;
            transition: background-color 0.3s;
        }

        .action-btns a:hover {
            background-color: #0056b3;
        }

        .action-btns form button {
            background-color: #dc3545;
        }

        .action-btns form button:hover {
            background-color: #c82333;
        }

        .no-products {
            text-align: center;
            color: red;
            font-size: 16px;
            padding: 20px;
        }

        .category-header {
            background-color: #e8f4ff;
            font-weight: bold;
            font-size: 18px;
            padding: 12px;
            text-align: left;
            border-bottom: 2px solid #ccc;
        }
        
        /* Hamburger icon */
        .menu-toggle {
            font-size: 28px;
            cursor: pointer;
            padding: 10px;
        }

        /* Sidebar menu */
        .sidebar {
            height: 100%;
            width: 0;
            position: fixed;
            z-index: 999;
            top: 0;
            left: 0;
            background-color: #333;
            overflow-x: hidden;
            transition: 0.3s;
            padding-top: 60px;
        }

        .sidebar a {
            padding: 12px 20px;
            text-decoration: none;
            font-size: 18px;
            color: white;
            display: block;
            transition: 0.2s;
        }

        .sidebar a:hover {
            background-color: #575757;
        }

        /* Close button inside sidebar */
        .close-btn {
            position: absolute;
            top: 15px;
            right: 25px;
            font-size: 30px;
            color: white;
        }

        .overlay {
            display: none;
            position: fixed;
            z-index: 998;
            width: 100%;
            height: 100%;
            top: 0;
            left: 0;
            background-color: rgba(0,0,0,0.4);
    </style>
    
    <script>
        function openSidebar() {
            document.getElementById("sidebar").style.width = "250px";
            document.getElementById("overlay").style.display = "block";
        }

        function closeSidebar() {
            document.getElementById("sidebar").style.width = "0";
            document.getElementById("overlay").style.display = "none";
        }
    </script>
</head>
<body>

<div class="container">

 <!-- Hamburger Icon -->
    <span class="menu-toggle" onclick="openSidebar()"><i class="bi bi-list"></i></span>

    <!-- Sidebar -->
    <div id="sidebar" class="sidebar">
        <a href="javascript:void(0)" class="close-btn" onclick="closeSidebar()">&times;</a>
        <a href="AdminDashboard.jsp"><i class="bi bi-house-door-fill"></i> Dashboard</a>
        <a href="GetAllServlet"><i class="bi bi-box-seam"></i> Product Management</a>
        <a href="OrderServlet"><i class="bi bi-cart-fill"></i> Order Management</a>
        <a href="UserServlet"><i class="bi bi-people-fill"></i> User Management</a>
        <a href="ManageCategories.jsp"><i class="bi bi-folder-fill"></i> Category Management</a>
    </div>

    <!-- Overlay -->
    <div id="overlay" class="overlay" onclick="closeSidebar()"></div>

    <!-- Your existing content -->
    <div class="content">
        <!-- Product details or other page content goes here -->
    </div>
    <h2>Product Details</h2>

    <!-- Search Bar Form -->
    <div class="search-bar">
        <form action="<%= request.getContextPath() + "/SearchServlet" %>" method="get">
            <input type="text" name="keyword" placeholder="Search products..." required />
            <button type="submit">Search</button>
        </form>
    </div>
    
    <a href="AdminDashboard.jsp"> <button class="home-button">Go to Home</button></a>

    <div class="add-product-btn">
        <a href="GetCategoryServlet">
            <button>+ Add New Product</button>
        </a>
    </div>

    <%
        Map<String, List<ProductModel>> groupedProducts = (Map<String, List<ProductModel>>) request.getAttribute("groupedProducts");
        if (groupedProducts != null && !groupedProducts.isEmpty()) {
            for (Map.Entry<String, List<ProductModel>> entry : groupedProducts.entrySet()) {
                String categoryName = entry.getKey();
                List<ProductModel> products = entry.getValue();
    %>
        <div class="category-header">Category: <%= categoryName %></div>

        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Description</th>
                <th>Price</th>
                <th>Stock</th>
                <th>Size</th>
                <th>Color</th>
                <th>Category ID</th>
                <th>Image</th>
                <th>Action</th>
            </tr>
            <%
                for (ProductModel product : products) {
            %>
            <tr>
                <td><%= product.getProductid() %></td>
                <td><%= product.getName() %></td>
                <td><%= product.getDescription() %></td>
                <td><%= product.getPrice() %></td>
                <td><%= product.getStock_quantity() %></td>
                <td><%= product.getSize() %></td>
                <td><%= product.getColor() %></td>
                <td><%= product.getCategory_id() %></td>
                <td><img src="<%= request.getContextPath() + "/" + product.getImage_url() %>" width="60" height="60"></td>
                <td class="action-btns">
                    <a href="UpdateServlet?productid=<%= product.getProductid() %>">Update</a>
                    <form action="DeleteServlet" method="post" style="display:inline;">
                        <input type="hidden" name="productid" value="<%= product.getProductid() %>">
                        <button type="submit">Delete</button>
                    </form>
                </td>
            </tr>
            <%
                }
            %>
        </table>
    <%
            }
        } else {
    %>
        <div class="no-products">No product data found.</div>
    <%
        }
    %>

</div>

</body>
</html>

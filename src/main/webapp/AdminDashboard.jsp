<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #f4f6f9;
            margin: 0;
        }

        .sidebar {
            height: 100vh;
            background: #1e1e2f;
            padding-top: 20px;
            color: white;
            position: fixed;
            width: 220px;
        }

        .sidebar h4 {
            text-align: center;
            margin-bottom: 30px;
        }

        .sidebar a {
            color: white;
            text-decoration: none;
            display: flex;
            align-items: center;
            padding: 12px 20px;
            transition: 0.3s;
            margin: 5px 15px;
            border-radius: 8px;
        }

        .sidebar a:hover {
            background: linear-gradient(90deg, #00c6ff, #0072ff);
            color: white;
        }

        .sidebar i {
            margin-right: 12px;
        }

        .main {
            margin-left: 220px;
            padding: 30px;
        }

        .dashboard-header {
            padding: 15px 30px;
            border-bottom: 1px solid #ccc;
            background-color: white;
            border-radius: 10px;
            margin-bottom: 30px;
        }

        .card {
            border: none;
            border-radius: 15px;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
            color: white;
        }

        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
        }

        .btn-go {
            background-color: white;
            border: none;
            color: black;
            padding: 8px 16px;
            font-weight: bold;
            border-radius: 6px;
        }

        .btn-go:hover {
            background-color: #e2e2e2;
        }
    </style>
</head>
<body>

<!-- Sidebar -->
<div class="sidebar">
    <h4><i class="bi bi-speedometer2"></i> Admin</h4>
    <a href="AdminDashboard.jsp"><i class="bi bi-house-door-fill"></i> Dashboard</a>
    <a href="GetAllServlet"><i class="bi bi-box-seam"></i> Product Management</a>
    <a href="OrderServlet"><i class="bi bi-cart-fill"></i> Order Management</a>
    <a href="UserServlet"><i class="bi bi-people-fill"></i> User Management</a>
    <a href="ManageCategories.jsp"><i class="bi bi-folder-fill"></i> Category Management</a>
    <a href="LogoutServlet"><i class="bi bi-box-arrow-right"></i> Logout</a>
</div>

<!-- Main content -->
<div class="main">
    <div class="dashboard-header">
        <h2>Welcome to Admin Dashboard</h2>
    </div>

    <div class="row g-4">
        <div class="col-md-4">
            <div class="card bg-primary p-4">
                <h5>Product Management</h5>
                <p>View, update, delete products</p>
                <a href="GetAllServlet" class="btn btn-go">Go</a>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card bg-success p-4">
                <h5>Order Management</h5>
                <p>Manage customer orders</p>
                <a href="OrderServlet" class="btn btn-go">Go</a>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card bg-warning p-4">
                <h5>User Management</h5>
                <p>Manage registered users</p>
                <a href="UserServlet" class="btn btn-go">Go</a>
            </div>
        </div>
        
        <div class="col-md-4">
        <div class="card bg-info p-4">
            <h5>Category Management</h5>
            <p>Create, update, and manage product categories</p>
            <a href="ManageCategories.jsp" class="btn btn-go">Go</a>
        </div>
    </div>
    </div>
</div>

</body>
</html>

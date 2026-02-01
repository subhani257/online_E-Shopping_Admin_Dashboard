<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert Product</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f7f7f7;
        padding: 40px;
    }

    nav {
        background-color: #333;
        padding: 10px;
        text-align: center;
        margin-bottom: 30px;
        border-radius: 5px;
    }

    nav a {
        color: white;
        text-decoration: none;
        margin: 0 15px;
        font-weight: bold;
    }

    nav a:hover {
        text-decoration: underline;
    }

    h2 {
        text-align: center;
        color: #333;
    }

    form {
        max-width: 500px;
        margin: auto;
        padding: 30px;
        background-color: #fff;
        border-radius: 10px;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
    }

    label {
        display: block;
        margin-top: 15px;
        margin-bottom: 5px;
        font-weight: bold;
    }

    input[type="text"],
    input[type="number"],
    textarea,
    select {
        width: 100%;
        padding: 10px;
        box-sizing: border-box;
        border: 1px solid #ccc;
        border-radius: 5px;
        resize: vertical;
    }

    textarea {
        height: 80px;
    }

    input[type="submit"] {
        margin-top: 20px;
        width: 100%;
        padding: 12px;
        background-color: #28a745;
        border: none;
        border-radius: 5px;
        color: white;
        font-size: 16px;
        cursor: pointer;
    }

    input[type="submit"]:hover {
        background-color: #218838;
    }

    .error-message {
        color: red;
        text-align: center;
        margin-bottom: 20px;
        font-weight: bold;
    }
</style>

<script>
function validateForm() {
    const price = document.getElementById('price').value.trim();
    const stock = document.getElementById('stock_quantity').value.trim();

    const priceVal = parseFloat(price);
    const priceRegex = /^\d+(\.\d{1,2})?$/;

    if (isNaN(priceVal) || priceVal <= 0 || !priceRegex.test(price)) {
        alert("Please enter a valid price (greater than 0, up to 2 decimal places).");
        return false;
    }

    const stockVal = parseInt(stock);
    const stockRegex = /^\d+$/;

    if (isNaN(stockVal) || stockVal < 0 || !stockRegex.test(stock)) {
        alert("Please enter a valid stock quantity (a non-negative integer).");
        return false;
    }

    return true;
}
</script>
</head>
<body>

<!-- ✅ Navigation Bar -->
<nav>
    <a href="AdminDashboard.jsp">Home</a>
    <a href="${pageContext.request.contextPath}/GetAllServlet">View Products</a>
    
</nav>

<h2>Enter Product Details</h2>

<c:if test="${not empty errorMessage}">
    <div class="error-message">${errorMessage}</div>
</c:if>

<form action="${pageContext.request.contextPath}/InsertServlet" method="post" enctype="multipart/form-data" onsubmit="return validateForm()">
    <label for="name">Product Name:</label>
    <input type="text" id="name" name="name" required>

    <label for="description">Description:</label>
    <textarea id="description" name="description" required></textarea>

    <label for="price">Price:</label>
    <input type="number" step="0.01" id="price" name="price" required>

    <label for="stock_quantity">Stock Quantity:</label>
    <input type="number" id="stock_quantity" name="stock_quantity" required>

    <label for="size">Size:</label>
    <input type="text" id="size" name="size" required pattern="(XS|S|M|L|XL|XXL|\d+)" title="Allowed: XS, S, M, L, XL, XXL, or numeric">

    <label for="color">Color:</label>
    <input type="text" id="color" name="color" required>

    <label for="category_id">Select Category:</label>
    <select id="category_id" name="category_id" required>
        <c:forEach var="cat" items="${category}">
            <option value="${cat.categoryId}">${cat.categoryName}</option>
        </c:forEach>
    </select>

    <label for="image_url">Image:</label>
    <input type="file" id="image_url" name="image_url" accept="image/*">

    <input type="submit" value="Submit">
</form>

</body>
</html>

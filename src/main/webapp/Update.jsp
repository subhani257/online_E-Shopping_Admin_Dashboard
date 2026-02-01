<%@ page import="java.util.List, online_eshopping.ProductModel, online_eshopping.ProductController,online_eshopping.CategoryController, online_eshopping.ProdctInterface" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    String pidParam = request.getParameter("productid");
    if (pidParam == null) {
        out.println("<p style='color:red;'>Missing product ID!</p>");
        return;
    }
    int productid = Integer.parseInt(pidParam);

    ProdctInterface productService = ProductController.getInstance();

    List<ProductModel> list = productService.getById(productid);

    if (list.isEmpty()) {
        out.println("<p style='color:red;'>Product not found for ID " + productid + ".</p>");
        return;
    }
    ProductModel product = list.get(0);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Product</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7fa;
            margin: 0;
            padding: 30px;
        }

        .container {
            max-width: 600px;
            background: #fff;
            margin: 0 auto;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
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
            margin-bottom: 25px;
        }

        label {
            display: block;
            margin-bottom: 6px;
            color: #555;
            font-weight: bold;
        }

        input[type="text"],
        input[type="number"],
        textarea {
            width: 100%;
            padding: 10px;
            margin-bottom: 20px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-size: 14px;
            box-sizing: border-box;
        }

        textarea {
            resize: vertical;
            min-height: 80px;
        }

        button {
            width: 100%;
            padding: 12px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        button:hover {
            background-color: #0056b3;
        }
    </style>
    
    <script>
function validateForm() {
    const price = document.getElementById('price').value.trim();
    const stock = document.getElementById('stock_quantity').value.trim();

    // Validate price
    const priceVal = parseFloat(price);
    const priceRegex = /^\d+(\.\d{1,2})?$/;

    if (isNaN(priceVal) || priceVal <= 0 || !priceRegex.test(price)) {
        alert("Please enter a valid price (greater than 0, up to 2 decimal places).");
        return false;
    }

    // Validate stock quantity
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

<div class="container">

<nav>
    <a href="AdminDashboard.jsp">Home</a>
    <a href="${pageContext.request.contextPath}/GetAllServlet">View Products</a>
    
</nav>
    <h2>Update Product #<%=product.getProductid()%></h2>
    <form action="${pageContext.request.contextPath}/UpdateServlet" method="post" enctype="multipart/form-data" onsubmit="return validateForm()">
    
        <input type="hidden" name="productid" value="<%=product.getProductid()%>">

        <label for="name">Name</label>
        <input type="text" name="name" id="name" value="<%=product.getName()%>" required>

        <label for="description">Description</label>
        <textarea name="description" id="description" required><%=product.getDescription()%></textarea>

        <label for="price">Price</label>
        <input type="number" step="0.01" name="price" id="price" value="<%=product.getPrice()%>" required>

        <label for="stock_quantity">Stock</label>
        <input type="number" name="stock_quantity" id="stock_quantity" value="<%=product.getStock_quantity()%>" required>

        <label for="size">Size</label>
        <input type="text" name="size" id="size" value="<%=product.getSize()%>" required pattern="(XS|S|M|L|XL|XXL|\d+)" title="Allowed: XS, S, M, L, XL, XXL, or numeric">

        <label for="color">Color</label>
        <input type="text" name="color" id="color" value="<%=product.getColor()%>" required>

        <label for="category_id">Select Category:</label>
<select id="category_id" name="category_id" required>
    <c:forEach var="cat" items="${category}">
        <option value="${cat.categoryId}" 
            <c:if test="${cat.categoryId == product.category_id}">selected</c:if>>
            ${cat.categoryName}
        </option>
    </c:forEach>
</select>
        

        

          <label for="image_url">Image:</label>
<input type="file" id="image_url" name="image_url" accept="image/*">

        <button type="submit">Save Changes</button>
    </form>
</div>

</body>
</html>

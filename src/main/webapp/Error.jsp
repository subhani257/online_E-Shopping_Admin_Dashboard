<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error - E-Shopping</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8d7da;
            color: #721c24;
            padding: 40px;
        }

        .error-box {
            background-color: #f5c6cb;
            padding: 20px;
            border: 1px solid #f5b7b1;
            border-radius: 6px;
            max-width: 600px;
            margin: 0 auto;
        }

        h1 {
            color: #a94442;
        }

        a {
            color: #721c24;
            font-weight: bold;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="error-box">
        <h1>Oops! Something went wrong.</h1>
        <p>${errorMessage}</p>

        <p><a href="AdminDashboard.jsp">Return to Dashboard</a> | <a href="GetAllServlet">View Products</a></p>
    </div>
</body>
</html>

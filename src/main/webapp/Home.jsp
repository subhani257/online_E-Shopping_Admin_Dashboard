<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>My Textile Store</title>
  <style>
    * {
      box-sizing: border-box;
      margin: 0;
      padding: 0;
    }

    body {
      font-family: 'Segoe UI', sans-serif;
      background-color: #f9f9f9;
      line-height: 1.6;
    }

    /* Top Header */
    .top-header {
      background: #2c3e50;
      color: white;
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 12px 30px;
    }

    .top-header .store-name {
      font-size: 24px;
      font-weight: bold;
    }

    .top-header .user-options a {
      color: white;
      text-decoration: none;
      margin-left: 20px;
      font-size: 14px;
    }

    .top-header .user-options a:hover {
      text-decoration: underline;
    }

    /* Navigation Bar */
    .nav-bar {
      background: #ecf0f1;
      padding: 12px 30px;
      display: flex;
      gap: 25px;
      font-weight: 500;
      justify-content: center;
    }

    .nav-bar a {
      color: #333;
      text-decoration: none;
    }

    .nav-bar a:hover {
      color: #e67e22;
    }

    /* Search Bar */
    .search-container {
      padding: 20px 30px;
      text-align: center;
    }

    .search-container input[type="text"] {
      width: 50%;
      padding: 10px;
      border-radius: 5px;
      border: 1px solid #ccc;
    }

    .search-container button {
      padding: 10px 20px;
      border: none;
      background-color: #e67e22;
      color: white;
      border-radius: 5px;
      cursor: pointer;
      margin-left: 10px;
    }

    /* Slideshow */
   .slideshow {
  width: 100%;
  max-height: 400px;
  overflow: hidden;
  position: relative;
}

.slideshow img {
  width: 100%;
  height: 400px;
  object-fit: cover;
  display: none; /* hide by default */
}

.slideshow img.active {
  display: block;
}
   
    

    .slides {
      position: relative;
    }

    .slide {
  display: none;
  width: 100%;
  height: auto;
  max-height: 400px;
  object-fit: contain;
  background-color: #000; /* optional: adds black bars behind image */
  margin: 0 auto;
}


    .slide.active {
      display: block;
      animation: fade 1.5s;
    }

    @keyframes fade {
      from { opacity: 0.4; }
      to { opacity: 1; }
    }

    .dots {
      text-align: center;
      position: absolute;
      bottom: 15px;
      width: 100%;
    }

    .dot {
      height: 12px;
      width: 12px;
      margin: 0 5px;
      background-color: #bbb;
      border-radius: 50%;
      display: inline-block;
      transition: background-color 0.4s ease;
      cursor: pointer;
    }

    .dot.active {
      background-color: #e67e22;
    }

    /* Product Sections */
    .section {
      padding: 30px;
    }

    .section h2 {
      margin-bottom: 20px;
      color: #333;
    }

    .product-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
      gap: 20px;
    }

    .product-card {
      background-color: white;
      border-radius: 10px;
      box-shadow: 0 2px 5px rgba(0,0,0,0.1);
      text-align: center;
      padding: 15px;
      transition: transform 0.2s;
    }

    .product-card:hover {
      transform: scale(1.03);
    }

    .product-card img {
      width: 100%;
      height: 200px;
      object-fit: cover;
      border-radius: 8px;
    }

    .product-card h4 {
      margin: 10px 0;
      font-size: 18px;
    }

    .product-card p {
      color: #888;
    }

    /* Footer */
    footer {
      background-color: #2c3e50;
      color: white;
      padding: 25px 30px;
      text-align: center;
      margin-top: 30px;
    }

    footer p {
      font-size: 14px;
    }
  </style>
</head>
<body>

  <!-- Top Header -->
  <div class="top-header">
    <div class="store-name">My Textile Store</div>
    <div class="user-options">
      <a href="#">Cart 🛒</a>
      <a href="#">Login</a>
      <a href="#">Signup</a>
    </div>
  </div>

  <!-- Category Navigation -->
  <div>
  <nav>
    <ul>
        <c:forEach var="category" items="${categories}">
            <li><a href="#">${category.categoryName}</a></li>
        </c:forEach>
    </ul>
</nav>
</div>


  <!-- Search Bar -->
  <div class="search-container">
    <form action="#" method="get">
      <input type="text" name="query" placeholder="Search for products...">
      <button type="submit">Search</button>
    </form>
  </div>

  <!-- Slideshow -->
  <div class="slideshow">
    <div class="slides">
      <img src="images/pexels-hazardos-1306248.jpg" class="slide active" alt="Slide 1">
      <img src="images/lena-laurentez-4NvIfSN0-BY-unsplash.jpg" class="slide" alt="Slide 2">
      <img src="images/pavol-stugel-pKuPsLke9Qs-unsplash.jpg" class="slide" alt="Slide 3">
      <img src="images/jametlene-reskp-e2TTcJXifEQ-unsplash.jpg" class="slide" alt="Slide 4">
    </div>
    <div class="dots">
      <span class="dot active" onclick="currentSlide(0)"></span>
      <span class="dot" onclick="currentSlide(1)"></span>
      <span class="dot" onclick="currentSlide(2)"></span>
      <span class="dot" onclick="currentSlide(3)"></span>
    </div>
  </div>

  <!-- New Arrivals -->
  <div class="section">
    <h2>New Arrivals</h2>
    <div class="product-grid">
      <div class="product-card">
        <img src="https://via.placeholder.com/200" alt="Product">
        <h4>Floral Kurti</h4>
        <p>Rs. 2,450.00</p>
      </div>
      <div class="product-card">
        <img src="https://via.placeholder.com/200" alt="Product">
        <h4>Men’s Shirt</h4>
        <p>Rs. 1,950.00</p>
      </div>
      <div class="product-card">
        <img src="https://via.placeholder.com/200" alt="Product">
        <h4>Kids Shorts</h4>
        <p>Rs. 950.00</p>
      </div>
    </div>
  </div>

  <!-- Top Items -->
  <div class="section">
    <h2>Top Selling</h2>
    <div class="product-grid">
      <div class="product-card">
        <img src="https://via.placeholder.com/200" alt="Product">
        <h4>Skin Lotion</h4>
        <p>Rs. 1,150.00</p>
      </div>
      <div class="product-card">
        <img src="https://via.placeholder.com/200" alt="Product">
        <h4>Women's Saree</h4>
        <p>Rs. 3,750.00</p>
      </div>
      <div class="product-card">
        <img src="https://via.placeholder.com/200" alt="Product">
        <h4>Men’s T-shirt</h4>
        <p>Rs. 1,150.00</p>
      </div>
    </div>
  </div>

  <!-- Footer -->
  <footer>
    <p>&copy; 2025 My Textile Store | Contact: support@textilestore.com</p>
  </footer>

  <!-- JS -->
  <script>
    let currentIndex = 0;
    const slides = document.querySelectorAll(".slide");
    const dots = document.querySelectorAll(".dot");

    function showSlide(index) {
      slides.forEach((slide, i) => {
        slide.classList.remove("active");
        dots[i].classList.remove("active");
      });
      slides[index].classList.add("active");
      dots[index].classList.add("active");
      currentIndex = index;
    }

    function nextSlide() {
      currentIndex = (currentIndex + 1) % slides.length;
      showSlide(currentIndex);
    }

    function currentSlide(index) {
      showSlide(index);
    }

    setInterval(nextSlide, 4000);
  </script>

</body>
</html>

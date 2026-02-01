package online_eshopping;

import java.io.*;
import java.util.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {

    // Get all products (or use actual filtered method in ProductController if available)
    private List<ProductModel> getAllProducts() {
        ProductController productController = ProductController.getInstance();
        return productController.getAllProduct();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        List<ProductModel> filteredProducts = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            // Fetch all products and filter by name (case-insensitive)
            List<ProductModel> allProducts = getAllProducts();
            for (ProductModel product : allProducts) {
                if (product.getName().toLowerCase().contains(keyword.toLowerCase())) {
                    filteredProducts.add(product);
                }
            }
        }

        // Group products by actual category names
        request.setAttribute("groupedProducts", groupProductsByCategory(filteredProducts));
        request.getRequestDispatcher("/Display.jsp").forward(request, response);
    }

    // Group products using actual category name from DB
    private Map<String, List<ProductModel>> groupProductsByCategory(List<ProductModel> products) {
        Map<String, List<ProductModel>> groupedProducts = new HashMap<>();
        for (ProductModel product : products) {
            String categoryName = getCategoryNameById(product.getCategory_id());
            groupedProducts.computeIfAbsent(categoryName, k -> new ArrayList<>()).add(product);
        }
        return groupedProducts;
    }

    // Fetch actual category name using CategoryId from DB
    private String getCategoryNameById(int categoryId) {
        String categoryName = "Unknown";

        try (Connection con = db_connection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT CategoryName FROM category WHERE CategoryId = ?")) {

            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                categoryName = rs.getString("CategoryName");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return categoryName;
    }
}

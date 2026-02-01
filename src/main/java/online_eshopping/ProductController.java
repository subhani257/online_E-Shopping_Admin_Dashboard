package online_eshopping;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductController implements ProdctInterface {

    // Singleton instance of ProductController
    private static ProductController instance;

    // Singleton instance of db_connection
    @SuppressWarnings("unused")
	private static final db_connection dbConnection = db_connection.getInstance();  // Singleton usage

    // Private constructor to prevent instantiation from other classes
    private ProductController() {
        // Any initialization if needed
    }

    // Public method to get the Singleton instance
    public static ProductController getInstance() {
        if (instance == null) {
            instance = new ProductController();
        }
        return instance;
    }

    @Override
    public boolean insertData(String name, String description, double price, int stock_quantity,
                              String size, String color, int category_id, String image_url) {

        boolean isSuccess = false;

        try (Connection con = db_connection.getConnection();  // Use Singleton connection
             Statement stmt = con.createStatement()) {

            // SQL QUERY
            String sql = "INSERT INTO product VALUES (0, '" + name + "', '" + description + "', " + price + ", "
                    + stock_quantity + ", '" + size + "', '" + color + "', " + category_id + ", '" + image_url + "')";

            int result = stmt.executeUpdate(sql);
            if (result > 0) {
                isSuccess = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    // Get product by ID
    @Override
    public List<ProductModel> getById(int productid) {

        ArrayList<ProductModel> productList = new ArrayList<>();

        try (Connection con = db_connection.getConnection();  // Use Singleton connection
             Statement stmt = con.createStatement()) {

            String sql = "SELECT * FROM online_shoppinh.product WHERE productid = " + productid;
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int productid1 = rs.getInt(1);
                String name = rs.getString(2);
                String description = rs.getString(3);
                double price = rs.getDouble(4);
                int stock_quantity = rs.getInt(5);
                String size = rs.getString(6);
                String color = rs.getString(7);
                int category_id = rs.getInt(8);
                String image_url = rs.getString(9);

                ProductModel pm = new ProductModel(productid1, name, description, price, stock_quantity, size, color, category_id, image_url);
                productList.add(pm);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return productList;
    }

    // Get all product data
    @Override
    public List<ProductModel> getAllProduct() {

        ArrayList<ProductModel> productLists = new ArrayList<>();

        try (Connection con = db_connection.getConnection();  // Use Singleton connection
             Statement stmt = con.createStatement()) {

            String sql = "SELECT * FROM online_shoppinh.product";
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int productid = rs.getInt(1);
                String name = rs.getString(2);
                String description = rs.getString(3);
                double price = rs.getDouble(4);
                int stock_quantity = rs.getInt(5);
                String size = rs.getString(6);
                String color = rs.getString(7);
                int category_id = rs.getInt(8);
                String image_url = rs.getString(9);

                ProductModel pm = new ProductModel(productid, name, description, price, stock_quantity, size, color, category_id, image_url);
                productLists.add(pm);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return productLists;
    }

    // Update product data
    @Override
    public boolean updatedata(int productId, String name, String description, double price,
                               int stock_quantity, String size, String color, int category_id, String image_url) {

        String sql = "UPDATE product SET name=?, description=?, price=?, stock_quantity=?, "
                + "size=?, color=?, category_id=?, image_url=? WHERE productid=?";

        try (Connection con = db_connection.getConnection();  // Use Singleton connection
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, description);
            ps.setDouble(3, price);
            ps.setInt(4, stock_quantity);
            ps.setString(5, size);
            ps.setString(6, color);
            ps.setInt(7, category_id);
            ps.setString(8, image_url);
            ps.setInt(9, productId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete product data
    @Override
    public boolean deletedata(int productid) {

        boolean isSuccess = false;

        String sql = "DELETE FROM product WHERE productid = " + productid;

        try (Connection con = db_connection.getConnection();  // Use Singleton connection
             Statement stmt = con.createStatement()) {

            int result = stmt.executeUpdate(sql);
            if (result > 0) {
                isSuccess = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    // Get products grouped by category
    @Override
    public Map<String, List<ProductModel>> getProductsGroupedByCategory() {
    	
    	



        Map<String, List<ProductModel>> groupedProducts = new HashMap<>();

        String sql = "SELECT p.*, c.CategoryName FROM online_shoppinh.product p JOIN online_shoppinh.category c ON p.category_id = c.CategoryId";

        try (Connection con = db_connection.getConnection();  // Use Singleton connection
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int productid = rs.getInt("productid");
                String name = rs.getString("name");
                String description = rs.getString("description");
                double price = rs.getDouble("price");
                int stock_quantity = rs.getInt("stock_quantity");
                String size = rs.getString("size");
                String color = rs.getString("color");
                int category_id = rs.getInt("category_id");
                String image_url = rs.getString("image_url");
                String categoryName = rs.getString("CategoryName");

                ProductModel product = new ProductModel(productid, name, description, price, stock_quantity, size, color, category_id, image_url);

                groupedProducts.computeIfAbsent(categoryName, k -> new ArrayList<>()).add(product);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return groupedProducts;
    }
    
 // Search products by name
    public List<ProductModel> searchProducts(String keyword) {
        List<ProductModel> filteredProducts = new ArrayList<>();
        String sql = "SELECT * FROM online_shoppinh.product WHERE name LIKE ?";

        try (Connection con = db_connection.getConnection();  // Use Singleton connection
             PreparedStatement ps = con.prepareStatement(sql)) {
             
            ps.setString(1, "%" + keyword + "%");  // Use '%' for wildcard search (case-insensitive)

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int productid = rs.getInt(1);
                String name = rs.getString(2);
                String description = rs.getString(3);
                double price = rs.getDouble(4);
                int stock_quantity = rs.getInt(5);
                String size = rs.getString(6);
                String color = rs.getString(7);
                int category_id = rs.getInt(8);
                String image_url = rs.getString(9);

                ProductModel pm = new ProductModel(productid, name, description, price, stock_quantity, size, color, category_id, image_url);
                filteredProducts.add(pm);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return filteredProducts;
    }

    
 

    
    
}

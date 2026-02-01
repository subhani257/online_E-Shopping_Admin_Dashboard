package online_eshopping;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryService {

    // Create a new category
    public boolean createCategory(CategoryModel category) {
        final String query = "INSERT INTO category (CategoryName, Description, Gender, IsActive) VALUES (?, ?, ?, ?)";
        try (Connection conn = db_connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, category.getCategoryName());
            stmt.setString(2, category.getDescription());
            stmt.setString(3, category.getGender());
            stmt.setBoolean(4, category.isActive());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get category by ID
    public CategoryModel getCategoryById(int id) {
        final String query = "SELECT * FROM category WHERE CategoryId = ?";
        try (Connection conn = db_connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToCategory(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get all categories
    public List<CategoryModel> getAllCategories() {
        List<CategoryModel> categories = new ArrayList<>();
        final String query = "SELECT * FROM category";

        try (Connection conn = db_connection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                categories.add(mapResultSetToCategory(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return categories;
    }

    // Update a category
    public boolean updateCategory(CategoryModel category) {
        final String query = "UPDATE category SET CategoryName = ?, Description = ?, Gender = ?, IsActive = ? WHERE CategoryId = ?";
        try (Connection conn = db_connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, category.getCategoryName());
            stmt.setString(2, category.getDescription());
            stmt.setString(3, category.getGender());
            stmt.setBoolean(4, category.isActive());
            stmt.setInt(5, category.getCategoryId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete a category
    public boolean deleteCategory(int id) {
        final String query = "DELETE FROM category WHERE CategoryId = ?";
        try (Connection conn = db_connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Helper to map result set to CategoryModel object
    private CategoryModel mapResultSetToCategory(ResultSet rs) throws SQLException {
        CategoryModel category = new CategoryModel();
        category.setCategoryId(rs.getInt("CategoryId"));
        category.setCategoryName(rs.getString("CategoryName"));
        category.setDescription(rs.getString("Description"));
        category.setGender(rs.getString("Gender"));
        category.setActive(rs.getBoolean("IsActive"));
        return category;
    }
}

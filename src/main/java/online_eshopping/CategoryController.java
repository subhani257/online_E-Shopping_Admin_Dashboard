package online_eshopping;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoryController {

    public List<CategoryModel> getAllCategories() {
        List<CategoryModel> categories = new ArrayList<>();
        String sql = "SELECT CategoryId, CategoryName, description, gender, isActive FROM category";

        try (Connection conn = db_connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CategoryModel cat = new CategoryModel(
                        rs.getInt("CategoryId"),
                        rs.getString("CategoryName"),
                        rs.getString("description"),
                        rs.getString("gender"),
                        rs.getBoolean("isActive")
                );
                categories.add(cat);
            }

        } catch (Exception e) {
            e.printStackTrace(); // Replace with logging if needed
        }

        return categories;
    }
}

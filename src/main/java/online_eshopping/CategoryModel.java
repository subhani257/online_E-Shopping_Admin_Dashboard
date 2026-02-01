package online_eshopping;

public class CategoryModel {
    private int categoryId;
    private String categoryName;
    private String description;
    private String gender;
    private boolean isActive;
    
    public CategoryModel() {
        // default constructor
    }


    // Constructor
    public CategoryModel(int categoryId, String categoryName, String description, String gender, boolean isActive) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.description = description;
        this.gender = gender;
        this.isActive = isActive;
    }

    // Getters and Setters
    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}

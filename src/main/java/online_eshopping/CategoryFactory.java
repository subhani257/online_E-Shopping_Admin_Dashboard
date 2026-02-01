package online_eshopping;

public class CategoryFactory {
	
	// Step 1: Private static instance
    private static CategoryFactory instance;

    // Step 2: Private constructor
    private CategoryFactory() {}

    // Step 3: Public method to get the single instance
    public static CategoryFactory getInstance() {
        if (instance == null) {
            instance = new CategoryFactory();
        }
        return instance;
    }
	
	 // Factory method to create CategoryModel object
    public static CategoryModel createCategory(int CategoryId, String CategoryName) {
        return new CategoryModel(CategoryId, CategoryName);
    }

}

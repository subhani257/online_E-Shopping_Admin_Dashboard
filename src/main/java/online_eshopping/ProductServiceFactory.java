package online_eshopping;

public class ProductServiceFactory {
	public static ProdctInterface getProductService() {
        // Return singleton instance
        return ProductController.getInstance();
    }

}

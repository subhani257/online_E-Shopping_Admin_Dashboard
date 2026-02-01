package online_eshopping;

import java.util.List;
import java.util.Map;

public interface ProdctInterface {
	boolean insertData(String name, String description, double price, int stock_quantity,
            String size, String color, int category_id, String image_url);

	List<ProductModel> getById(int productid);

	List<ProductModel> getAllProduct();

	boolean updatedata(int productId, String name, String description, double price,
            int stock_quantity, String size, String color, int category_id, String image_url);

	boolean deletedata(int productid);

	Map<String, List<ProductModel>> getProductsGroupedByCategory();

}

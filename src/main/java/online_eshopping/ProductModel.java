package online_eshopping;

public class ProductModel {
	private int productid;
	private String name;
	private String description;
	private double price;
	private int stock_quantity;
	private String size;
	private String color;
	private int category_id;
	private String image_url;
	
	
	public ProductModel(int productid, String name, String description, double price, int stock_quantity, String size,
			String color, int category_id, String image_url) {
		
		this.productid = productid;
		this.name = name;
		this.description = description;
		this.price = price;
		this.stock_quantity = stock_quantity;
		this.size = size;
		this.color = color;
		this.category_id = category_id;
		this.image_url = image_url;
	}


	public int getProductid() {
		return productid;
	}


	public void setProductid(int productid) {
		this.productid = productid;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public int getStock_quantity() {
		return stock_quantity;
	}


	public void setStock_quantity(int stock_quantity) {
		this.stock_quantity = stock_quantity;
	}


	public String getSize() {
		return size;
	}


	public void setSize(String size) {
		this.size = size;
	}


	public String getColor() {
		return color;
	}


	public void setColor(String color) {
		this.color = color;
	}


	public int getCategory_id() {
		return category_id;
	}


	public void setCategoryid(int category_id) {
		this.category_id = category_id;
	}


	public String getImage_url() {
		return image_url;
	}


	public void setImage_url(String image_url) {
		this.image_url = image_url;
	}
	
	
	
	




	

	

	
	

}

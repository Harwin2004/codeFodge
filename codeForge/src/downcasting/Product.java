package downcasting;

public class Product {
	
	private String brand;
	private double price;
	public Product() {
		super();
	}
	public Product(String brand, double price) {
		super();
		this.brand = brand;
		this.price = price;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
}

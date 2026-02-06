package capGemini;

public class mobile implements Comparable<mobile> {
	String brand;
	double price;
	String color;
	
	public mobile(String brand, double price, String color) {
		super();
		this.brand = brand;
		this.price = price;
		this.color = color;
	}

	@Override
	public int compareTo(mobile o) {
		return this.brand.compareTo(o.brand);
	}

	@Override
	public String toString() {
		return "mobile [brand=" + brand + ", price=" + price + ", color=" + color + "]";
	}
	
	
	
}

package shoeShop;

public class Shoe implements Comparable<Shoe>{
	private double price;
	private int size;
	private String brand;
	private String type;
	
	Shoe(double price, int size, String brand, String type){
		this.price = price;
		this.size = size;
		this.brand = brand;
		this.type = type;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Override
	public int compareTo(Shoe s) {
		return this.brand.compareTo(s.brand);
	}
	
	@Override
	public String toString() {
		 return "Shoe [ Price : "+this.price+"  Brand : "+this.brand+"  Size : "+this.size+"  Model : "+this.type+" ]"
;	 }
	
	
}

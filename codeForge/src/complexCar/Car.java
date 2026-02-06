package complexCar;

public class Car {
	private String brand;
	private int price;
	
	Car(String brand, int price){
		setBrand(brand);
		setPrice(price);
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}

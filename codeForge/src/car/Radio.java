package car;

public class Radio {
	private String brand;
	private double price;
	
	Radio(String model, double price){
		setModel(model);
		setPrice(price);
	}
	
	String getModel(){
		return brand;
	}
	
	void setModel(String brand) {
		this.brand = brand;
	}
	
	double getPrice() {
		return price;
	}
	
	void setPrice(double price) {
		this.price = price;
	}
}

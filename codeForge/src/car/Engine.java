package car;

public class Engine {
	private String fuelType;
	private double horsePower;
	
	Engine(String model, double price){
		setFuelType(model);
		setHorsePower(price);
	}
	
	String getFuelType(){
		return fuelType;
	}
	
	void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	
	double getHorsePower() {
		return horsePower;
	}
	
	void setHorsePower(double horsePower) {
		this.horsePower = horsePower;
	}
}

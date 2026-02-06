package complexCar;

public class NormalCar extends Car{
	private double mileage;
	private String fuelTankCap;
	private Engine e;
	

	NormalCar(double mileage, String fuelTankCap, String brand, int price, int horsePower){
		super(brand, price);
		setMileage(mileage);
		setFuelTankCap(fuelTankCap);
		e = new Engine(horsePower);
	}
	
	public Engine getE() {
		return e;
	}

	public void setE(Engine e) {
		this.e = e;
	}
	
	public double getMileage() {
		return mileage;
	}

	public void setMileage(double mileage) {
		this.mileage = mileage;
	}

	public String getFuelTankCap() {
		return fuelTankCap;
	}

	public void setFuelTankCap(String fuelTankCap) {
		this.fuelTankCap = fuelTankCap;
	}
	
	public void displayDetail() {
		System.out.println(getBrand() + "\n" + getPrice() + "\n" +  getMileage() + "\n" +  getMileage());
	}
}

package complexCar;

public class ElectricCar extends Car{
	
	private Battery b;
	
	ElectricCar(String brand, int price, int batteryCap, double range){
		super(brand, price);
		b = new Battery(batteryCap, range);
		
	}
	
	
	public Battery getB() {
		return b;
	}


	public void setB(Battery b) {
		this.b = b;
	}


	public void displayDetail() {
		System.out.println(getBrand() + "\n" + getPrice());
	}
}

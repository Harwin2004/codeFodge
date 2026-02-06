package capGemini;

public class Car {
	
	private double price;
	private String color;
	private String brand;
	 Engine engine;
	Amp amp;
	
	public Car(double price, String color, String brand, double enginePrice, int enginePower) {
		this.price = price;
		this.color = color;
		this.brand = brand;
		this.engine = new Engine(enginePower, enginePrice);
	}
	
	public void race() {
		
	}
	
	public void createAmp(String brand) {
		amp = new Amp(brand);
	}
	
	public void start() {
		engine.start();
		System.out.println("car has been started");
	}

	@Override
	public String toString() {
		return "Car [price=" + price + ", color=" + color + ", brand=" + brand + ", engine=" + engine + ", amp=" + amp
				+ "]";
	}
	
	
	
	
	
	
}

package capGemini;

public class Engine {
	private int power;
	private double price;
	
	
	public int getPower() {
		return power;
	}
	public double getPrice() {
		return price;
	}
	
	public Engine(int power, double price) {
		this.power = power;
		this.price = price;
	}
	
	public void start() {
		System.out.println("Engine has been started");
	}
	@Override
	public String toString() {
		return "Engine [power=" + power + ", price=" + price + "]";
	}
	
	
}

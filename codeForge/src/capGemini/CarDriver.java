package capGemini;

public class CarDriver {
	public static void main(String[] args) {
		Car car = new Car(25000, "black", "BMW", 5000, 500);
		System.out.println(car);
		car.createAmp("anime");
		System.out.println(car);
		
		car.start();
		System.out.println(car.amp);
	}
}

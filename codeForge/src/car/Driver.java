package car;

public class Driver {
	public static void main(String[] args) {
		Car c = new Car("Electricity", 1020);
		
		c.addRadio("TuneIn", 96.8);
		
		
		System.out.println(c.r.getModel());
		System.out.println(c.r.getPrice());
		
		System.out.println(c.e.getFuelType());
		System.out.println(c.e.getHorsePower());
		
		
		
		
		
	}
}

package car;

public class Car {
	Radio r;
	Engine e;
	
	void addRadio(String model, double price){
		if(r == null) {
			r = new Radio(model, price);
		}
	}
	Car(String fuelType, double horsePower){
		e = new Engine(fuelType, horsePower);
	}
}

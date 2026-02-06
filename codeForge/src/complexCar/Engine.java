package complexCar;

public class Engine {
	private int horsePower;
	
	Engine(int horsePower){
		setHorsePower(horsePower);
	}

	public int getHorsePower() {
		return horsePower;
	}

	public void setHorsePower(int horsePower) {
		this.horsePower = horsePower;
	}
}

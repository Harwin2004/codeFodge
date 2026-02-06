package complexCar;

public class Battery {
	private int batteryCap;
	private double range;
	
	Battery(int batteryCap, double range){
		setBatteryCap(batteryCap);
		setRange(range);
	}

	public int getBatteryCap() {
		return batteryCap;
	}

	public void setBatteryCap(int batteryCap) {
		this.batteryCap = batteryCap;
	}

	public double getRange() {
		return range;
	}

	public void setRange(double range) {
		this.range = range;
	}
}

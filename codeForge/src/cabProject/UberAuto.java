package cabProject;

public class UberAuto implements Cab{
	private boolean meterBox;
	
	public UberAuto(boolean meterBox) {
		super();
		this.meterBox = meterBox;
	}

	public boolean isMeterBox() {
		return meterBox;
	}
	
	public void setMeterBox(boolean meterBox) {
		this.meterBox = meterBox;
	}

	public void booking() {
		System.out.println("Uber Auto has been boooked.");
	}
}

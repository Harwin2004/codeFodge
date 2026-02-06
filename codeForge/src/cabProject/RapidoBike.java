package cabProject;

public class RapidoBike implements Cab {
	private boolean sideStand;
	
	public RapidoBike(boolean sideStand) {
		super();
		this.sideStand = sideStand;
	}

	public boolean isSideStand() {
		return sideStand;
	}

	public void setSideStand(boolean sideStand) {
		this.sideStand = sideStand;
	}

	public void booking() {
		System.out.println("Rapido bike has been boooked.");
	}
}

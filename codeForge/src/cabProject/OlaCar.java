package cabProject;

public class OlaCar implements Cab{
	private boolean steering;
	
	public OlaCar(boolean steering) {
		super();
		this.steering = steering;
	}

	public boolean isSteering() {
		return steering;
	}

	public void setSteering(boolean steering) {
		this.steering = steering;
	}

	public void booking() {
		System.out.println("Ola Car has been boooked.");
	}
	
}

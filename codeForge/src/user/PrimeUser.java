package user;

public class PrimeUser extends User{
	private double subcribeAmount;
	private int planDuration;
	
	PrimeUser(String username, String password, String email, double subcribeAmount,
			int planDuration, String doorNo, String street, String city, int pinCode) {
		super(username, password, email, doorNo, street, city, pinCode);
		setSubcribeAmount(subcribeAmount);
		setPlanDuration(planDuration);
	}

	public double getSubcribeAmount() {
		return subcribeAmount;
	}

	public void setSubcribeAmount(double subcribeAmount) {
		this.subcribeAmount = subcribeAmount;
	}

	public int getPlanDuration() {
		return planDuration;
	}

	public void setPlanDuration(int planDuration) {
		this.planDuration = planDuration;
	}
	
	
	public void primeUserDetail() {
		super.userDetail();
		System.out.println("Subscribe Amount : " + subcribeAmount);
		System.out.println("Plan Duration : " + planDuration + " year");
	}
	
}

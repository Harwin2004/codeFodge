package user;

public class UserAddress {
	
	private String doorNo;
	private String Street;
	private String city;
	private int pinCode;
	
	UserAddress(String doorNo, String street, String city, int pinCode){
		setDoorNo(doorNo);
		setStreet(street);
		setCity(city);
		setPinCode(pinCode);
	}

	public String getDoorNo() {
		return doorNo;
	}

	public void setDoorNo(String doorNo) {
		this.doorNo = doorNo;
	}

	public String getStreet() {
		return Street;
	}

	public void setStreet(String street) {
		Street = street;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getPinCode() {
		return pinCode;
	}

	public void setPinCode(int pinCode) {
		this.pinCode = pinCode;
	}
	
	public void userAddress() {
		System.out.println("Address : " + getDoorNo() + ", " + getStreet() + ", " + getCity() + ", " + getPinCode());
	}
	
	
}

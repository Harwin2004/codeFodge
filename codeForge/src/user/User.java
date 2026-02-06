package user;

public class User {
	private String username;
	private String password;
	private String email;
	UserAddress address;
	
	User(String username, String password, String email, String doorNo, 
			String street, String city, int pinCode){
		setUserName(username);
		setPassword(password);
		setEmail(email);
		address = new UserAddress(doorNo, street, city, pinCode);
	}
	
	
	public String getUserName() {
		return username;
	}
	public void setUserName(String userName) {
		this.username = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	public void userDetail() {
		System.out.println("Username : " + username);
		System.out.println("Password : " + password);
		System.out.println("Email : " + email);
		address.userAddress();
	}
	
}

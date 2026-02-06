package user;

public class UserDriver {
	public static void main(String[] args) {
		User harwin = new User("Harwin S", "abcdefgh", "harwins2004@gmail.com", "11/A", "gandhi street", "chennai", 600099);
		harwin.userDetail();
		
		System.out.println();
		System.out.println();
		
		PrimeUser hustin = new PrimeUser("Hustin S", "abcdefgh", "hustin2008@gmail.com",500,1, "11/A", "gandhi street", "chennai", 600099);
		hustin.primeUserDetail();
	}
}

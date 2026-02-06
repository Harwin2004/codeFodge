package capGemini;

import java.util.*;

import downcasting.Mobile;

public class Main {
	public static void main(String[] args) {
		mobile[] mobiles = {
				new mobile("Samsung", 20000, "Black"),
			    new mobile("Apple", 120000, "White"),
			    new mobile("OnePlus", 45000, "Blue"),
			    new mobile("Xiaomi", 18000, "Green"),
			    new mobile("Realme", 15000, "Yellow"),
			    new mobile("Vivo", 22000, "Red"),
			    new mobile("Oppo", 25000, "Silver"),
			    new mobile("Nokia", 17000, "Gray"),
			    new mobile("Motorola", 30000, "Purple"),
			    new mobile("Google Pixel", 65000, "Gold")
		};
		
		Arrays.sort(mobiles);
		for(mobile m: mobiles) {
			System.out.println(m.toString());
		}
		
		System.out.println("Choose your own sorting attribute");
		System.out.println("Press 1 for price sorting");
		System.out.println("Press 2 for color sorting");
		
		Scanner sc = new Scanner(System.in);
		int userChoise = sc.nextInt();
		if(userChoise == 1) Arrays.sort(mobiles,new SortPrice());
		else Arrays.sort(mobiles,new sortColor());
		
		for(mobile m: mobiles) {
			System.out.println(m.toString());
		}
		
		
	}
}

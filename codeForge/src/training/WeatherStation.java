package training;

import java.util.Scanner;

public class WeatherStation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] temp = new int[7];
		String[] day = {"Monday","Tuesday","Wedsday","Thursday","Friday","Saturday","Sunday"};
		
		for(int i =0;i<temp.length;i++) {
			temp[i] = sc.nextInt();
		}
		
		for(int i =0 ; i<temp.length-1 ; i++) {
			
			boolean significallyHotter = check(temp[i], temp[i+1]);
			
			if(significallyHotter) {
				System.out.println(day[i+1] + " is hotter that " + day[i] +  " more than 5 degree celcius\n");
			}else {
				System.out.println(day[i+1] + " is not hotter that " + day[i] +  " more than 5 degree celcius\n");
			}
		}
	}
	
	public static boolean check(int a, int b) {
		int difference = b-a;
		if(difference >= 5) {
			return true;
		}else {
			return false;
		}
	}
}

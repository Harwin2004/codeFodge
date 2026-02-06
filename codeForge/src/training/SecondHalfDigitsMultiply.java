package training;

import java.util.Scanner;

public class SecondHalfDigitsMultiply {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int no = sc.nextInt();
		int length = (no + "").length();
		
		if(length %2 ==0) {
			multiplyDight(length, no);
		}else {
			System.out.println("Enter even count numbers");
		}
	}
	
	public static void multiplyDight(int length, int no) {
		int power = (int) Math.pow(10, length/2);
		int secondHalf = no % power;
		
		int multiply = 1;
		while(secondHalf != 0) {
			int digit = secondHalf %10;
			multiply *= digit;
			secondHalf /= 10;
		}
		
		System.out.println(multiply);
	}
}

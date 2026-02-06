package training;

import java.util.Arrays;
import java.util.Scanner;

public class FirstHalfAdding_secondHalfMultiply {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int no = sc.nextInt();
		int length = (no + "").length();
		int[] arr = new int[2];
		
		if(length %2 ==0) {
			
			addDight(length, no, arr);
			multiplyDight(length, no, arr);
			
			System.out.println(Arrays.toString(arr));
		}else {
			System.out.println("Enter even count numbers");
		}
	}
	public static void multiplyDight(int length, int no, int[] arr) {
		int power = (int) Math.pow(10, length/2);
		int secondHalf = no % power;
		
		int multiply = 1;
		while(secondHalf != 0) {
			int digit = secondHalf %10;
			multiply *= digit;
			secondHalf /= 10;
		}
		
		arr[1] = multiply;;
	}
	
	public static void addDight(int length, int no, int[] arr) {
		int power = (int) Math.pow(10, length/2);
		int firstHalf = no / power;
		
		int add = 0;
		while(firstHalf != 0) {
			int digit = firstHalf %10;
			add += digit;
			firstHalf /= 10;
		}
		
		arr[0] = add;
	}
}

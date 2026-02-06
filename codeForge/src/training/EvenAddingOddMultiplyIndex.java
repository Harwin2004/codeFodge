package training;

import java.util.Arrays;
import java.util.Scanner;

public class EvenAddingOddMultiplyIndex {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = {1,2,3,4,5};
		int[] result = answer(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(result));
	}
	
	public static int[] answer(int[] arr) {
		
		int add = 0;
		int multiply = 1;
		
		for(int i=0 ; i<arr.length ; i++) {
			if(i%2 == 0) {
				add += arr[i];
			}else {
				multiply *= arr[i];
			}
		}
		
		return new int[] {add, multiply};
	}
}

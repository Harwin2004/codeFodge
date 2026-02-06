package training;

import java.util.Scanner;

public class SwappingNumberArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] num = new int[n];
		for(int i =0 ; i<n ; i++) {
			num[i] = sc.nextInt();
		}
		
		for(int i=0 ; i<n-1 ; i++) {
			boolean isNegative = check(num[i], num[i+1]);
			if(isNegative) {
				swapping(i, i+1, num);
			}
		}
		
		for(int a: num) {
			System.out.print(a + " ");
		}
		
	}
	
	public static boolean check(int a, int b) {
		int difference = a-b;
		if(difference < 0) {
			return true;
		}
		return false;
	}
	
	public static int[] swapping(int a, int b, int[] arr) {
		int temp = arr[b];
		arr[b] = arr[a];
		arr[a] = temp;
		return arr;
	}
}

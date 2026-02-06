package assignments;

import java.util.Scanner;

public class ReverseArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("enter array lenght => ");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		
		System.out.print("enter the array ->");
		for(int i=0; i<n;i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.print("The reverse array is ->");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[n-i-1] + " ");
		}
	}
}


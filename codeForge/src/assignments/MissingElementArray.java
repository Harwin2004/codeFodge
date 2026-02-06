package assignments;

import java.util.Scanner;

public class MissingElementArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("enter array lenght => ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.print("enter the array -> ");
		for(int i=0; i<n;i++) {
			arr[i] = sc.nextInt();
		}
		
		
		for(int i=0 ; i<n-1 ; i++) {
			check(arr[i+1],arr[i]);
		}
		
	}
	
	public static void check(int a, int b) {
		int difference = a-b;
		if (difference != 1) {
			for(int i=b+1;i<a;i++) {
				System.out.println(i);
			}
		}
	}
}

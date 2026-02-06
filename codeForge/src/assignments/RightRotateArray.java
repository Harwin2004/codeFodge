package assignments;

import java.util.Scanner;

public class RightRotateArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("enter array lenght => ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.print("enter the array -> ");
		for(int i=0; i<n;i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter the no of rotation -> ");
		int rotate = sc.nextInt();
		
		int iter=1;
		while(iter<=rotate) {
			int temp =arr[arr.length-1];
			for(int i=arr.length-1;i>=0;i--) {
				if(i == 0) {
					arr[i] = temp;
				}else {
					arr[i] = arr[i-1];
				}
			}
			iter++;
		}
		
		System.out.print("The reverse array is -> ");
		for(int j=0;j<arr.length;j++) {
			System.out.print(arr[j] + " ");
		}
	}
}
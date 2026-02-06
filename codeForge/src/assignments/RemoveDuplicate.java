package assignments;

import java.util.Scanner;

public class RemoveDuplicate {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter array length => ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.print("Enter the array elements -> ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("The duplicate elements -> ");
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = i+1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    arr[i] = Integer.MIN_VALUE;
                }
            }
        }   
        for(int a:arr) {
        	if(a != Integer.MIN_VALUE) {
        		System.out.print(a + " ");
        	}
        }
    }
}

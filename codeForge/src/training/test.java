package training;

import java.util.Scanner;

public class test {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter array length => ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.print("Enter the array elements -> ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int duplicateCount = 0;

        System.out.print("The duplicate elements -> ");
        for (int i = 0; i < n; i++) {
        	
            for (int j = i+1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    arr[i] = Integer.MIN_VALUE;
                    arr[j] = Integer.MIN_VALUE;
                }
            }
        }   
        boolean first = true;
        for(int a:arr) {
        	if(a != Integer.MIN_VALUE && first) {
        		System.out.println(a);
        		first = false;
        	}
        }
        
        //System.out.println("Unique count = " + uniqueCount);
    }

}

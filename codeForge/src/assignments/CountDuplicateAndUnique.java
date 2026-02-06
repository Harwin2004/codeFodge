package assignments;

import java.util.Scanner;

public class CountDuplicateAndUnique {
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
        int count = 0;

        System.out.print("The duplicate elements -> ");
        for (int i = 0; i < n; i++) {
        	boolean check = true;
            for (int j = i+1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    arr[i] = Integer.MIN_VALUE;
                    if(check) {
                    	count++;
                    	check = false;
                    }
                }
            }
        }   
        System.out.println(count);
        for(int a:arr) {
        	if(a == Integer.MIN_VALUE) {
        		duplicateCount++;
        	}
        }
        int uniqueCount = n-duplicateCount-count;
        
        System.out.println("Duplicate count = " + duplicateCount);
        System.out.println("Unique count = " + uniqueCount);
    }

}

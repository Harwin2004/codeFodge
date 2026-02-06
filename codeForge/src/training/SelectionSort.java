package training;

import java.util.Arrays;

public class SelectionSort {
	public static void main(String[] args) {
		int arr[] = {72, 15, 94, 37, 56, 88, 12, 63, 41, 5, 
	             77, 29, 60, 19, 83, 46, 34, 91, 25, 68, 
	             3, 54, 39, 97, 11, 48, 7, 85, 31, 66};
	
		int i =0 ;
		while(i < arr.length) {
			int minIndex = 0;
			int min = arr[i];
			
			for(int j=i+1 ; j<arr.length ; j++) {
				if(min > arr[j]) {
					minIndex= j;
					min = arr[j];
				}
			}
			if(min != arr[i]) {
				int temp = arr[i];
				arr[i] = arr[minIndex];
				arr[minIndex] = temp;
			}
			i++;
		}
		
		System.out.println(Arrays.toString(arr));
	}
}

package stringProblem;

import java.util.Arrays;

public class SelectionSorting {
	public static void main(String[] args) {
		int arr[] = {1,4,2,5,3,5,5,2,5,2};
		
		
		for(int i=0; i<arr.length ; i++) {
			int min = i;
			for(int j= i+1; j< arr.length ; j++) {
				if(arr[j] < arr[min]) {
					min = j;
				}
			}
			int temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;
			
		}
		
		System.out.println(Arrays.toString(arr));
	}
	
	
}

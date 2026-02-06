package sortingAlgorithm;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int arr[] = {1,3,5,7,6,4,2};
		
		for(int i=0 ; i<arr.length ; i++) {
			for(int j=i ; j<arr.length ; j++) {
				if(arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		System.out.println(Arrays.toString(arr));
	}
}

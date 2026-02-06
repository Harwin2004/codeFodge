package sortingAlgorithm;

import java.util.Arrays;

public class SelectionSort {
	public static void main(String[] args) {
		int arr[] = {5,4,3,2,1};
		
		int i =0;
		while(i < arr.length) {
			int min = arr[i];
			int minIndex = i;
			
			for(int j = i+1; j<arr.length ; j++) {
				if(min > arr[j]) {
					min = arr[j];
					minIndex = j;
				}
			}
			if(minIndex != arr[i]) {
				int temp = arr[i];
				arr[i] = arr[minIndex];
				arr[minIndex] = temp;
			}
			i++;
		}
		
		System.out.println(Arrays.toString(arr));
	}
}

package sortingAlgorithm;

import java.util.Arrays;

public class CyclicSort {
	public static void main(String[] args) {
		int arr[] = {4,3,2,7,8,2,3,1};
		
		int i=0;
		while(i<arr.length) {
			int correct = arr[i]-1;
			if(arr[i] != arr[correct]) {
				swap(arr, i, correct);
			}else {
				i++;
			}
		}
		System.out.println(Arrays.toString(arr));
	}
	
	static void swap(int arr[], int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
	}
}

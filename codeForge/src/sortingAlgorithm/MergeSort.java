package sortingAlgorithm;

import java.util.Arrays;

public class MergeSort {
	public static void main(String[] args) {
		int arr[] = {5,4,3,2,1};
		
		mergeSort(arr, 0, arr.length);
		
		System.out.println(Arrays.toString(arr));
		
	}
	
	static void mergeSort(int[] arr, int start, int end) {
		
		if(end - start == 1) {
			return;
		}
		int mid = start + (end - start) / 2;
		
		mergeSort(arr, start, mid);
		mergeSort(arr, mid, end);
		
		merge(arr, start, mid, end);
		
	}
	
	static void merge(int arr[], int start, int mid, int end) {
		//using arr.length is hard coding
		int result[] = new int[end - start];
		
		int i=start;
		int j=mid;
		int k=0;
		
		
		while(i < mid && j < end) {
			if(arr[i] < arr[j]) {
				result[k++] = arr[i++];
			}else {
				result[k++] = arr[j++];
			}
		}
		
		while(i< mid) {
			result[k++] = arr[i++];
		}
		while(j<end) {
			result[k++] = arr[j++];
		}
		
		k=0;
		for(int a: result) {
			arr[start + k++] = a; 
		}
	}
	
}

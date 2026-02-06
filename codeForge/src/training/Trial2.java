package training;

import java.util.Arrays;

public class Trial2 {
	public static void main(String[] args) {
		int arr[] = {3,4,-1,1};
		
		int i=0;
		while(i<arr.length) {
			int correct = arr[i] - 1;
			if(arr[i] >= 1 && arr[i] != arr[correct]) {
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

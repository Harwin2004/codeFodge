package training;

import java.util.Arrays;

public class NthMaximumNumberInArray {
	public static void main(String[] args) {
		int n = 3;
		int arr[] = {1,2,3,4,5,6,7,7,7,7,7};
		
		int maxIndex = 0;
		int max = 0;
		for(int i=0; i<n ; i++) {
			for(int j=0 ; j<arr.length ; j++) {
				if(arr[maxIndex] < arr[j]) {
					maxIndex = j;
				}
			}
			max = arr[maxIndex];
			arr[maxIndex] = -9999999;
		}
		
		System.out.println(max);
		System.out.println(Arrays.toString(arr));
	}
}

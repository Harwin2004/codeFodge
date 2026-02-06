package leetCode;

import java.util.Arrays;

public class No832 {
	public static void main(String[] args) {
		int image[][] = {};
		
		int arr[] = {1,2,3,4,5,6};
		reverseArray(arr);
		for(int i=0 ; i<image.length ; i++) {
			reverseArray(image[i]);
			for(int j=0 ; j<image[i].length ; j++) {
				if(image[i][j] == 0) image[i][j] = 1;
				else image[i][j] = 0;
			}
		}
		
	}
	
	static void reverseArray(int[] arr) {
		for(int i=0 ; i< arr.length/2 ; i++) {
			int temp = arr[i];
			arr[i] = arr[arr.length-1-i];
			arr[arr.length-1-i] = temp;
		}
	}
}
//sucessfull
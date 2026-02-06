package training;

import java.util.Arrays;

public class MountainArray {
	public static void main(String[] args) {
		int[] arr = {3,5,5};
		int max = Arrays.stream(arr).max().getAsInt();
		int length = arr.length;
		System.out.println(mountainArray(arr, max, length));
		System.out.println(max);
		
	}
	
	public static boolean mountainArray(int[] arr, int max, int length) {
		
		for(int i=0 ; arr[i]< max ; i++) {
			if(!(arr[i] < arr[i+1])) {
				return false;
			}
		}
		for(int i=length-1 ; arr[i]> max ; i--) {
			if(!(arr[i] > arr[i+1])) {
				return false;
			}
		}
		return true;
	}
}

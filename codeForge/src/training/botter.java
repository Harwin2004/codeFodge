package training;

import java.util.Arrays;

public class botter {
	public static void main(String[] args) {
		int arr1[] = {1,3,5,7,9};
		int arr2[] = {2,4,6,8,10};
		
		int res[] = new int[arr1.length + arr2.length];
		
		int i = 0;
		int j=0;
		int index = 0;
		while(i<arr1.length) {
			res[index++] = arr1[i++];
			res[index++] = arr2[j++];
		}
		
		System.out.println(Arrays.toString(res));
	}
}

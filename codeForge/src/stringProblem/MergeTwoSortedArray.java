package stringProblem;

import java.util.Arrays;

public class MergeTwoSortedArray {
	public static void main(String[] args) {
		int arr1[] = {10, 20, 30, 40, 50};
		int arr2[] = {15, 25, 35};
		
		int res[] = merge(arr1, arr2);
		System.out.println(Arrays.toString(res));
	}
	
	static int[] merge (int[] arr1, int[] arr2) {
		int res[] = new int[arr1.length + arr2.length];
		int i = 0;
		int j = 0;
		
		for(int k=0 ; i<arr1.length && j<arr2.length ; k++) {
			
			if(arr1[i] < arr2[j] ) {
				res[k] = arr1[i++];
			}else {
				res[k] = arr2[j++];
			}		
			
		}
		
		System.out.println(Arrays.toString(res));
		int value1 = arr1[i-1];
		int value2 = arr2[j-1];
		
		if(value1<value2) {
			res[res.length-2] = value1;
			res[res.length-1] = value2;
		}else {
			res[res.length-2] = value2;
			res[res.length-1] = value1;
		}
		
		return res;
	}
}

package training;

import java.util.Arrays;

public class Move0ToEndArray {
	public static void main(String[] args) {
		int[] nums = {0,0,1,2,3};
		
		
//		for(int i=0 ; i<nums.length-1 ; i++) {
//			for(int j=0 ; j<nums.length-1 ; j++) {
//				if(nums[j]==0) {
//					swapping(j, j+1, nums);
//				}
//			}
//		}
		int j;
		
		j =nums.length;
		for(int i=1 ; i<nums.length; i++) {
			if(nums[i]==0) {
				swapping(i, i-1, nums);
				j--;
			}
		}
		System.out.println(Arrays.toString(nums));
		
		
		j =nums.length-1;
		for(int i=0 ; i<nums.length-1; i++) {
			if(nums[i]==0) {
				swapping(i+1, i, nums);
				j--;
			}
		}
		System.out.println(Arrays.toString(nums));
	}
	
	public static int[] swapping(int a, int b, int[] arr) {
		int temp = arr[b];
		arr[b] = arr[a];
		arr[a] = temp;
		//System.out.println(Arrays.toString(arr));
		return arr;
	}
}

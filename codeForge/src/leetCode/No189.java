package leetCode;

import java.util.Arrays;

public class No189 {
	public static void main(String[] args) {
		int[] nums ={1,2,3,4,5,6,7};
		int k = 10;
		
		k %= nums.length;
		
		for(int i=0 ; i<k ; i++) {
			rightRotateArray(nums);
		}
		System.out.println(Arrays.toString(nums));
	}
	public static void rightRotateArray(int[] nums) {
		int temp = nums[nums.length -1];
		for(int i=nums.length -1 ; i>0 ; i--) {
			nums[i] = nums[i-1];
		}
		nums[0] = temp;
	}
}

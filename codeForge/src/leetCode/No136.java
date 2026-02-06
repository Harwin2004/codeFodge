package leetCode;

import java.util.Arrays;

public class No136 {
	public static void main(String[] args) {
		int nums[] = {4,1,2,1,2};
		
		Arrays.sort(nums);
		System.out.println(Arrays.toString(nums));
		if(nums.length == 1) {
			System.out.println(nums[0]);
		}
		
		boolean isEvenLength = nums.length%2 == 0;
		
		boolean flag = true;
		int i =0 ;
		while(flag) {
			System.out.println(nums[i] +" + "+ nums[i+1] +" => "+(nums[i] != nums[i+1]));
			if(nums[i] != nums[i+1]) {
				flag = false;
				System.out.println(nums[i]);
			}
			if(!isEvenLength && nums[i] == nums[nums.length-2]) {
				flag = false;
				System.out.println(nums[i+2]);
			}else {
				i+=2;
			}
		}
	}
}
//sucessfull
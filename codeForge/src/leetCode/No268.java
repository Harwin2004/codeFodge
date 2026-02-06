package leetCode;

import java.util.Arrays;

public class No268 {
	public static void main(String[] args) {
		int nums[] = {1};
		
		
		Arrays.sort(nums);
		if(nums[0] == 1) {
			System.out.println(0);System.exit(1);
		}
		System.out.println(Arrays.toString(nums));
		
		for(int i=0 ; i< nums.length-1 ; i++) {
			System.out.println( nums[i+1] + " - " + nums[i] + " => " + (nums[i+1] - nums[i] == 2));
			if(nums[i+1] - nums[i] == 2 ) {
				System.out.println(nums[i]+1);
				System.exit(1);
			}
		}
		
		System.out.println("hello");
		System.out.println(nums[nums.length-1] + 1);
	}
}
//sucessfull
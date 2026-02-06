package leetCode;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class No645 {
	public static void main(String[] args) {
		int nums[] = {8,7,3,5,3,6,1,4};
		
		Arrays.sort(nums);
		
		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		int missing = 0;
		int duplicate = 0;
		int i =1;
		for(int a: nums) {
			if(set.contains(a)) duplicate = a;
			set.add(a);
			System.out.println(i + " == " + a);
			if(!set.contains(i)) missing = i;
			i++;
		}
		if(missing == 0) missing = nums[nums.length-1] + 1;
		System.out.println(set);
		System.out.println(Arrays.toString(new int[] {duplicate, missing}));
	}
}
//sucessfull



//		Arrays.sort(nums);
//		System.out.println(Arrays.toString(nums));
//		int missingNumber = 0;
//		int duplicateNumber = 0;
//		boolean flag1 = true;
//		boolean flag2 = true;
//		
//		for(int i=0 ; i<nums.length-1 ; i++) {
//			System.out.println(i+1 + " != " + nums[i] + " => " + (i+1 != nums[i]));
//			if(i+1 != nums[i] && flag1) {
//				missingNumber = i+1;
//				flag1 = false;
//			}
//			if(nums[i] == nums[i+1] && flag2) {
//				duplicateNumber = nums[i];
//				flag2 = false;
//			}
//			if(!flag1 && !flag2) break;
//		}
//		if(duplicateNumber != 0 && missingNumber == 0) missingNumber = duplicateNumber+1;
//		
//		System.out.println(Arrays.toString(new int[] {duplicateNumber, missingNumber}));
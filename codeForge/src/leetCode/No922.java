package leetCode;

import java.util.Arrays;

public class No922 {
	public static void main(String[] args) {
		int nums[] = {4,2,5,7};
		
		int i = 0;
		int j = 1;
		
		while(i<nums.length-1 && j<nums.length) {
			if(nums[i] % 2 != 0 && nums[j] % 2 !=1) {
				int temp = nums[i];
				nums[i] = nums[j];
				nums[j] = temp;
				i+=2;
				j+=2;
			}
			if(i<nums.length-1 && nums[i] % 2 == 0) i+=2;
			if(j<nums.length && nums[j] % 2 == 1) j+=2;
			System.out.println("i -> " + i);
			System.out.println("j -> " + j);
			System.out.println();
		}
		
		System.out.println(Arrays.toString(nums));
	}
}
//sucessfull
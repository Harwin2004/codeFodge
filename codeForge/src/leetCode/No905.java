package leetCode;

import java.util.Arrays;

public class No905 {
	public static void main(String[] args) {
		int nums[] = {0,1};
		int i = 0;
		int j = nums.length-1;
		
		System.out.println(i);
		System.out.println(j);
		System.out.println((nums[i] % 2 == 0 && nums[j] % 2 == 1));
		while(i<j) {
			if(nums[i] % 2 == 1 && nums[j] % 2 == 0) {
				int temp = nums[i];
				nums[i] = nums[j];
				nums[j] = temp;
				i++;j--;
			}
            
			if(nums[i] % 2 == 0) i++;
			if(nums[j] % 2 == 1) j--;
		}
		System.out.println(Arrays.toString(nums));
		
	}
}
//sucessfull
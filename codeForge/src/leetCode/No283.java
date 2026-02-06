package leetCode;

import java.util.Arrays;

public class No283 {
	public static void main(String[] args) {
		int nums[] = {0,1,0,3,12};
		
		int i=0;
		int j=nums.length-1;
		
		while(i<j) {
			if(nums[i] == 0) {
				for(int k=i ; k<j ; k++) {
					nums[k] = nums[k+1];
					nums[k+1] = 0;
				}
				System.out.println(Arrays.toString(nums));
				j--;
			}else {
				i++;
			}
		}
		
		
	}
}
//sucessfull
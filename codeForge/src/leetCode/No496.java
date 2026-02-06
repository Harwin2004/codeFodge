package leetCode;

import java.util.Arrays;

public class No496 {
	public static void main(String[] args) {
		int nums1[] = {4,1,2};
		int nums2[] = {1,2,3,4};
		int res[] = new int[nums1.length];
		
		for(int i=0 ; i<nums1.length ; i++) {
			for(int j=0 ; j<nums2.length ; j++){
				if(nums1[i] == nums2[j]) {
					int min = nums2[j];
					int target = -1;
					int k = j;
					while(k<nums2.length) {
						if(min < nums2[k]) {
							target = nums2[k];
							//nums2[k] = Integer.MIN_VALUE;
							break;
						}
						k++;
					}
					res[i] = target;
					break;
				}
				
			}
		}
		System.out.println(Arrays.toString(res));
		
		
	}
}
//sucessfull
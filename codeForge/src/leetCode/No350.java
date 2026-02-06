package leetCode;

import java.util.ArrayList;

public class No350 {
	public static void main(String[] args) {
		int nums1[] = {4,9,5};
		int nums2[] = {9,4,9,8,4};
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for(int i=0 ; i<nums1.length ; i++) {
			for(int j=0 ; j<nums2.length ; j++) {
				if(nums1[i] == nums2[j] && nums2[j] != Integer.MIN_VALUE) {
					list.add(nums1[i]);
                    nums2[j] = Integer.MIN_VALUE;
                    break;
				}
			}
		}
		
		
		System.out.println(list);
	}
}
//sucessfull
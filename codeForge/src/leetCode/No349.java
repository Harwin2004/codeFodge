package leetCode;

import java.util.HashSet;

public class No349 {
	public static void main(String[] args) {
		int nums1[] = {4,9,5};
		int nums2[] = {9,4,9,8,4};
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		for(int i=0 ; i<nums2.length ; i++) {
			for(int j=0 ; j<nums1.length ; j++) {
				if(nums2[i] == nums1[j]) {
					set.add(nums2[i]);
				}
			}
		}
		
		System.out.println(set);
	}
}

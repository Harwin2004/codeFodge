package leetCode;

import java.util.Arrays;

public class No4 {
	public static void main(String[] args) {
		int nums1[] = {1,3};
		int nums2[] = {2,4};
		
		int merge[] = new int[nums1.length + nums2.length];
		
		int i = 0;
		int j = 0;
		int index = 0;
		
		while(i<nums1.length && j<nums2.length) {
			if(nums1[i] < nums2[j]){
				merge[index++] = nums1[i++];
			}else {
				merge[index++] = nums2[j++];
			}
		}
		while(i<nums1.length) {
			merge[index++] = nums1[i++];
		}
		while(j<nums2.length) {
			merge[index++] = nums2[j++];
		}
		
		if(merge.length % 2 == 0) {
			int sum = merge[merge.length/2] + merge[(merge.length-1)/2];
			System.out.println(sum/2.0);
		}else {
			System.out.println(merge[merge.length/2]);
		}
		System.out.println("i -> " + i);
		System.out.println("j -> " + j);
		System.out.println("index -> " + index);
		System.out.println(Arrays.toString(merge));
	}
}
//sucessfull
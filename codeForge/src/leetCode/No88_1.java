package leetCode;

import java.util.Arrays;

public class No88_1 {
	public static void main(String[] args) {
		int arr1[] = {0,0,3,0,0,0,0,0,0};
		int arr2[] = {-1,1,1,1,2,3};
		int m = 3;
		int n = 6;
		
		merge(arr1, arr2, m, n);
		System.out.println(Arrays.toString(arr1));
	}
	
	static void merge (int[] nums1, int[] nums2, int m, int n) {
		int i = 0;
		int j = 0;		
		
		if(n == 0) {
			return;
		}
		
		
		while(i<m && nums1[nums1.length-1] ==0) {
			if(nums1[i] <= nums2[j]) {
				i++;
			}else {
				leftShift(nums1, i);
				m++;
				nums1[i++] = nums2[j++];
				
			}
		}
//		System.out.println(Arrays.toString(nums1));
//		System.out.println(i + ", " + j);
		replace(nums1, nums2, i, j);
	}
	
	static void leftShift(int[] nums1, int index) {
		for(int i=nums1.length-1 ; i>index ; i--) {
			nums1[i] = nums1[i-1];
		}
	}
	
	static void replace(int[] nums1, int[] nums2 , int i, int j) {
		while(j<nums2.length) {
			nums1[i++] = nums2[j++];
		}
	}
}
//sucessfull
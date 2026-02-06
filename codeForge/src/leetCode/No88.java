package leetCode;

import java.util.Arrays;

public class No88 {
	public static void main(String[] args) {
		int arr1[] = {1,2,3,0,0,0};
		int arr2[] = {2,5,6};
		int m = 3;
		int n = 3;
		
		merge(arr1, arr2, m, n);
		System.out.println(Arrays.toString(arr1));
	}
	
	static void merge (int[] nums1, int[] nums2, int m, int n) {
		int res[] = new int[m + n];
		int i = 0;
		int j = 0;
		int k=0;
		
		while(i<m && j<n) {
			
			if(nums1[i] < nums2[j] && nums1[i] != 0) {
				res[k++] = nums1[i++];
			}else if(nums2[j] != 0){
				res[k++] = nums2[j++];
			}		
			
		}
		
		while(i < m) {
			res[k++] = nums1[i++];
			
		}
		while(j < n) {
			res[k++] = nums2[j++];
		}
		
		nums1 = nums2 = res;
		
	}
}
//failed
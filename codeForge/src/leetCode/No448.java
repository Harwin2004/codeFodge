package leetCode;

import java.util.ArrayList;
import java.util.Arrays;

public class No448 {
	public static void main(String[] args) {
		int nums[] = {1,1};
		Arrays.sort(nums);
		ArrayList<Integer> list = new ArrayList<>();
		
		System.out.println(Arrays.toString(nums) + " => " + nums.length);
		int i=1;
		int j =0;
		while(j!=nums.length-1) {
			System.out.println("i -> " + i);
			System.out.println("j -> " + j + "(" + nums[j] + ")");
			
			if(i == nums[j] && nums[j] != nums[j+1]) {
				i++;
				j++;
			}if(i == nums[j]) {
				j++;
			}else {
				System.out.println("hi");
				int start = i+1;
				int end = nums[j];
				while(start <end) {
					list.add(start++);
				}
				i =end;
				j++;
			}
			System.out.println(list);
			System.out.println();
//			System.out.println(list + " , i -> " + i);
//			System.out.println();
		}
		
		
	}
}
//failed

















































//		Integer arr[]= Arrays.stream(nums).distinct().sorted().boxed().toArray(Integer[] :: new);
//		
//		System.out.println(Arrays.toString(arr));
//		
//		ArrayList<Integer> list = new ArrayList<>();
//		
//		if(arr.length == 1) {
//			System.out.println((arr[0] + 1));
//		}
//		
//		for(int i=0 ; i<arr.length-1 ; i++) {
//			if(arr[i+1] - arr[i] > 1) {
//				int start = arr[i];
//				int end = arr[i+1];
//				while(end - start != 1) {
//					start++;
//					list.add(start);
//				}
//			}
//		}
//		
//		
//		int start = arr[arr.length -1];
//		int end = nums.length;
//		
//		System.out.println(start + " < " + end + " => " + (start < end));
//		while(start < end) {
//			start++;
//			list.add(start);
//			System.out.println(start);
//		}
//		
//		System.out.println(list);
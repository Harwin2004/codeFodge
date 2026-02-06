package leetCode;

import java.util.HashSet;

public class No217 {
	public static void main(String[] args) {
		int[] nums = {1,2,3};
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		for(int a : nums) {
			if(set.contains(a)) {
				System.out.println(true);
				System.exit(1);
			}
			set.add(a);
		}
		
		System.out.println(false);
	}
}
//sucessfull
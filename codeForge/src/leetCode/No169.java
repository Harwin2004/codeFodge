package leetCode;

import java.util.*;

public class No169 {
	public static void main(String[] args) {
		int nums[] = {3,2,3};
		int halfLength = nums.length / 2;
		
		HashMap<Integer,Integer> map = new HashMap<Integer, Integer>();
		
		for(int k: nums) {
			if(map.containsKey(k)) {
				int count = map.get(k);
				map.put(k, count+1);
			}else {
				map.put(k, 1);
			}
		}
		
		Set<Map.Entry<Integer, Integer>> entry = map.entrySet();
		
		System.out.println(map);
		for(Map.Entry<Integer, Integer> e : entry) {
			if(e.getValue() > halfLength) {
				System.out.println(e.getKey());
				System.exit(1);
			}
		}
	}
}
//sucessfull
package leetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class No347 {
	public static void main(String[] args) {
		int [] nums = {3,0,1,0};
		int k = 2;
		
		int[] arr = new int[k];
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int a : nums) {
			map.put(a, map.getOrDefault(a, 0) + 1);
		}
		
		
		int n = 0;	
		ArrayList<Map.Entry<Integer, Integer>> list = new ArrayList<Map.Entry<Integer,Integer>>(map.entrySet());
		Collections.sort(list,(a,b) -> Integer.compare(b.getValue(), a.getValue()));
		System.out.println(list);
		
		for(Map.Entry<Integer, Integer> a : list) {
			if(n<k) {
				arr[n] = a.getKey();
				System.out.println(a.getKey() + " -> " + a.getValue());
			}
			n++;
		}
		Integer[] arr1 = list.stream().toArray(Integer[] :: new);
		
		System.out.println(Arrays.toString(arr));
	}
}

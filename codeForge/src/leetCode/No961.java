package leetCode;

import java.util.HashMap;
import java.util.Map;

public class No961 {
	public static void main(String[] args) {
		int nums[] = {5,1,5,2,5,3,5,4};
		
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int a: nums) map.put(a, map.getOrDefault(a, 0) + 1);
		
		System.out.println(map);
		
		int max = 0;
		int value = 0;
		
		
		for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if(max < entry.getValue()) {
				max = entry.getValue();
				value = entry.getKey();
			}
		}
		System.out.println(value);
	}
}
//sucessfull
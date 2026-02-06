package leetCode;

import java.util.HashMap;

public class No594 {
	public static void main(String[] args) {
		int nums[] = {1,3,2,2,5,2,3,7};
		
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int a : nums) {
			int count = 1;
			if(map.containsKey(a)) count +=map.get(a);
			map.put(a, count);
		}
		System.out.println(map);


		Integer[] keys = map.keySet().toArray(Integer[] :: new);
		Integer[] values = map.values().toArray(Integer[] :: new);
		
		int max = 0;
		for(int i=0 ; i<keys.length ; i++) {
			for(int j=i+1 ; j<keys.length ; j++) {
				if(keys[i] - keys[j] == 1 || keys[i] - keys[j] == -1) {
					if(max < values[i]+values[j]) {
						max = values[i]+values[j];
					}
				}
			}
		}
		System.out.println(max);
	}
}
//sucessfull
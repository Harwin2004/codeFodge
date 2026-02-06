package stringProblem;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class LuckyIntegerArray {
	public static void main(String[] args) {
		int arr[] = {1,2,2,3,3,3,4,4,4,4,5,5,5,5,5,5};
		
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int i=0 ; i<arr.length ; i++) {
			int count = (!map.containsKey(arr[i])) ? 1 : map.get(arr[i])+1;
			map.put(arr[i], count);
		}
		
		int max = 0;
		
		Set<Map.Entry<Integer, Integer>> entry = map.entrySet();
		
		for(Map.Entry<Integer, Integer> e : entry) {
			if(e.getKey() == e.getValue()) {
				if(max < e.getValue()) {
					max = e.getValue();
				}
			}
		}
		System.out.println(max);
		System.out.println(map);
//		int maxValue = Collections.max(map.values());
//		int maxKey = map.get
		//System.out.println();
	}
}

package leetCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class No884 {
	public static void main(String[] args) {
		String s1 = "this apple is sweet";
		String s2 = "this apple is sour";
		
		String str1[] = s1.split(" ");
		String str2[] = s2.split(" ");
		
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		ArrayList<String> list = new ArrayList<String>();
		
		
		for(String word : str1) {
			map.put(word, map.getOrDefault(word, 0) +1);
		}
		
		for(String word : str2) {
			map.put(word, map.getOrDefault(word, 0) +1);
		}
		
		System.out.println(map);
		
		for(Map.Entry<String, Integer> entry : map.entrySet()) {
			if(entry.getValue() == 1) list.add(entry.getKey());
		}
		System.out.println(list.toArray());
	}
}
//sucessfull
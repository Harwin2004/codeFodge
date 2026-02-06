package leetCode;

import java.util.LinkedHashMap;
import java.util.Map;

public class No443_1 {
	public static void main(String[] args) {
		//char[] chars = {aabbbb};
		String s = "aabbbbeeeeffgg";
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		
		for(char ch : s.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		
		StringBuilder str = new StringBuilder();
		System.out.println(map);
		for(Map.Entry<Character, Integer> entry : map.entrySet()) {
			str.append(entry.getKey());
			if(entry.getValue() != 1) str.append(entry.getValue());
		}
		
		System.out.println(str.toString());
	}
}
// cant understand
package leetCode;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class No387 {
	public static void main(String[] args) {
		String s = "loveleetcode";
		
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		
		for(int i=0 ; i<s.length() ; i++) {
			char ch = s.charAt(i);
			int count = 1;
			if(map.containsKey(ch))  {
				count += map.get(ch);
			}
				map.put(ch, count);	
		}
		
		Set<Map.Entry<Character, Integer>> entry = map.entrySet();
		for(Map.Entry<Character, Integer> e: entry) {
			if(e.getValue() == 1) {
				System.out.println(e.getKey());
				System.out.println(s.indexOf(e.getKey()));
				System.exit(1);
			}
		}
		System.out.println(-1);
	}
}
//sucessfull
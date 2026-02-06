package leetCode;

import java.util.*;

public class No409 {
	public static void main(String[] args) {
		String s = "abccccdd";
		
		HashMap<Character, Integer> map = new HashMap<>();
		
		for(int i=0 ; i<s.length() ; i++) {
			char ch = s.charAt(i);
			int count = 1;
			if(map.containsKey(ch)) {
				count += map.get(ch);
			}
			map.put(ch, count);
		}
		
		Set<Map.Entry<Character, Integer>> entry = map.entrySet();
		
		int count = 0;
		boolean isOddAdded = false;
		for(Map.Entry<Character, Integer> e : entry) {
			if(e.getValue() % 2 == 0) {
				count += e.getValue();
			}else if(!isOddAdded) {
				count+=e.getValue();
				isOddAdded = true;
			}else {
				count+=e.getValue()-1;
			}
		}
		
		System.out.println(count);
	}
}
//sucessfull
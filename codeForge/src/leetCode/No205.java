package leetCode;

import java.util.HashMap;

public class No205 {
	public static void main(String[] args) {
		String s = "badc";
		String t = "baba";
		
		HashMap<String, String> map = new HashMap<String, String>();
		
		for(int i=0 ; i< s.length() ; i++) {
			String ch1 = s.charAt(i) + "";
			String ch2 = t.charAt(i) + "";
			if(!map.containsValue(ch2)) {
				map.put(ch1, ch2);
			}
		}
		
		String result = "";
		
		for(int i=0 ; i<s.length() ; i++) {
			//System.out.println("hi");
			String ch1 = s.charAt(i) + "";
			result += map.get(ch1);
		}
		
		System.out.println(t);
		System.out.println(result);
		System.out.println(t.equals(result));
	}
}
//sucessfull
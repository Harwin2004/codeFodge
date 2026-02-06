package leetCode;

import java.util.HashMap;

public class No290 {
	public static void main(String[] args) {
		String pattern = "abba";
		String s = "dog cat cat fish";
		
		System.out.println(wordPattern(pattern, s));
		
	}
	
	public static boolean wordPattern(String pattern, String s) {
		String arr[] = s.split(" ");
        String result = "";

        if(pattern.length() != arr.length) return false;
		
		HashMap<String, String> map = new HashMap<>();
		
		for(int i=0 ; i< pattern.length() ; i++) {
			String key = pattern.charAt(i) + "";
			if(!map.containsKey(key) && !map.containsValue(arr[i])) {
				map.put(key, arr[i]);
			}
			result += map.get(key) + " ";
		}
		return (result.trim().equals(s));
    }
}
//sucessfull
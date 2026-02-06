package leetCode;

import java.util.ArrayList;
import java.util.List;

public class No49 {
	public static void main(String[] args) {
		String strs[] = {"eat","tea","tan","ate","nat","bat"};
		
		List<List<String>> list1 = new ArrayList<List<String>>();
		
		for(int i=0 ; i<strs.length ; i++) {
			
			String word = strs[i];
			ArrayList<String> list = new ArrayList<String>();
			list.add(word);
			
			if(word != "") {
				for(int j=i+1 ; j<strs.length ; j++) {
					//System.out.println(word + " --> " + strs[j] + " ==> " + new StringBuilder(strs[j]).reverse().toString().equals(word));
					if(strs[j] != "" && (word + word ).contains(strs[j]) || new StringBuilder(strs[j]).reverse().toString().equals(word)) {
						list.add(strs[j]);
						strs[j] = "";
					}
				}
				list1.add(list);
			}
		}
		System.out.println(list1);
	}
}
//failed
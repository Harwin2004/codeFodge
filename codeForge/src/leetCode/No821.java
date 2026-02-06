package leetCode;

import java.util.ArrayList;
import java.util.Arrays;

public class No821 {
	public static void main(String[] args) {
		String s = "loveleetcode";
		char c = 'e';
		
		int result[] = new int[s.length()];
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(-999);
		for(int i=0 ; i<s.length() ; i++) {
			if(s.charAt(i) == c) list.add(i);
		}
		
		System.out.println(list);
		int index = 1;
		for(int i=0 ; i<s.length() ;i++) {
			
			System.out.println(i + " -> " + index);
			
			if(i>list.get(index) && index !=list.size()-1) index++;
			
			
			int front = Math.abs(i-list.get(index));
			int back = Math.abs(i-list.get(index-1));
			
			result[i] = Math.min(back, front);
		}
		
		System.out.println(Arrays.toString(result));
	}
}
//failed
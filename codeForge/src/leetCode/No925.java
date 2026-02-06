package leetCode;

import java.util.ArrayList;
import java.util.Arrays;

public class No925 {
	public static void main(String[] args) {
		String name = "a";
		String typed = "aaaaaaaaaaaaaaaaa";
		
		Character[] str1 = count(name);
		Character[] str2 = count(typed);
		
		System.out.println(Arrays.toString(str1));
		System.out.println(Arrays.toString(str2));
		if(str1.length != str2.length) return;
		
		int i=0;
		
		while(i<str1.length) {
			System.out.println(i);
			System.out.println(str1[i] != str2[i]);
			System.out.println(str1[i+1] > str2[i+1]);
			System.out.println();
			if(str1[i] != str2[i] || str1[i+1] > str2[i+1]) {
				System.out.println("bye");
				return;
			}
			i+=2;
		}
		System.out.println(true);
		
		//System.out.println(count(name).toString());
	}
	
	static Character[] count(String s) {
		ArrayList<Character> list = new ArrayList<Character>();
		
		char prev = s.charAt(0);
		int count = 1;
		for(int i=1 ; i<s.length() ; i++) {
			char ch = s.charAt(i);
			if(ch != prev) {
				list.add(prev);
				list.add((char)count);
				prev = ch;
				count = 1;
			}else count++;
		}
		list.add(prev);
		list.add((char)count);
		
		return list.toArray(Character[] :: new);
	}
}
//sucessfull
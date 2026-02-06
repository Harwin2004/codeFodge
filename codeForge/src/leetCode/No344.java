package leetCode;

import java.util.Arrays;

public class No344 {
	public static void main(String[] args) {
		char s[] = {'h','e','l','l','o'};
		
		for(int i=0 ; i<s.length/2 ; i++) {
			char temp = s[s.length-1-i];
			s[s.length-1-i] = s[i];
			s[i] = temp;
		}
		
		System.out.println(Arrays.toString(s));
	}
}
//sucessfull
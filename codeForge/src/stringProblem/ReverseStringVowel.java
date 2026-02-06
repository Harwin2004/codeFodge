package stringProblem;

import java.util.Arrays;

public class ReverseStringVowel {
	public static void main(String[] args) {
		String input = "leetcode";
		String[] data = input.split("");
		String check = "aeiou";
		int j=0,k=data.length-1;
		
		
		for(int i=0;i<data.length/2-1 ; i++) {
			if(!checker(input.charAt(j))) {
				j++;
			}
			if(!checker(input.charAt(k))) {
				k--;
			}
			if(checker(input.charAt(j)) && checker(input.charAt(k))) {
				String temp = data[j];
				data[j] = data[k];
				data[k] = temp;
				j++;
				k--;
			}
		}
		System.out.println(Arrays.toString(data));		
	}
	
	public static boolean checker(char ch) {
		ch = Character.toLowerCase(ch);
		
		if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
			return true;
		}
		
		return false;
	}
}

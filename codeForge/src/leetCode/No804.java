package leetCode;

import java.util.HashSet;

public class No804 {
	public static void main(String[] args) {
		String words[] = {"gin","zen","gig","msg"};
		
		String[] morse = {
			    ".-","-...","-.-.","-..",".","..-.","--.","....","..",".---",
			    "-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-",
			    "..-","...-",".--","-..-","-.--","--.."
			};
		System.out.println(morse.length);
		System.out.println((int) 'a');
		
		HashSet<String> set = new HashSet<String>();
		
		for(String word: words) {
			String code = "";
			for(char ch : word.toCharArray()) {
				int letter = ch - 'a';
				code += morse[letter];
			}
			set.add(code);
		}
		
		System.out.println(set.size());
	}
}
//sucessfull
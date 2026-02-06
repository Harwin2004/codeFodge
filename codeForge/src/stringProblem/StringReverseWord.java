package stringProblem;

import java.util.Arrays;
import java.util.Scanner;

public class StringReverseWord {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String : ");
		String input = sc.nextLine();
		
		input = input.toLowerCase().trim();
		String[] s = input.split("[ ]+");
		
		for(int i=0 ; i<s.length/2 ; i++) {
			String temp = s[i];
			s[i] = s[s.length -1 -i];
			s[s.length -1 -i] = temp;
		}
		
		System.out.println(Arrays.toString(s));
				
	}
}

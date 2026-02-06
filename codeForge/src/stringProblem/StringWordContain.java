package stringProblem;

import java.util.Scanner;

public class StringWordContain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String input = sc.nextLine();
		input = input.toLowerCase();
		
		String[] bad = {"bad", "hate", "ugly"};
		System.out.println(check(bad, input));
		
	}
	public static boolean check(String[] bad, String input) {
		for(int i=0 ; i< bad.length ; i++) {
			if(input.contains(bad[i])) {
				return true;
			}
		}
		return false;
	}
}

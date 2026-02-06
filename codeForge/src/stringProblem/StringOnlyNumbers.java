package stringProblem;

import java.util.Scanner;

public class StringOnlyNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String : ");
		String input = sc.nextLine();
		input = input.toLowerCase();
		
		System.out.println(checkConstrain(input));
	}
	
	public static boolean checkConstrain(String input) {
		for(int i=0 ;i<input.length() ; i++) {
			if(! Character.isDigit(input.charAt(i))) {
				return false;
			}
		}
		return true;
	}
}

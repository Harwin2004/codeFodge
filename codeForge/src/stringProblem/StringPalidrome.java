package stringProblem;

import java.util.*;

public class StringPalidrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String : ");
		String input = sc.nextLine();
		
		input = input.toLowerCase();
		String modifiedInput = removeConstrain(input);
		String reverseInput = StringFunction.reverse(modifiedInput);
		
		System.out.println("modified Input => " + modifiedInput);
		System.out.println("reverse => " + reverseInput);
		
		System.out.println( StringFunction.isPalidrome(modifiedInput, reverseInput));
		
	}
	
	public static String removeConstrain(String input) {
		String modifiedInput = "";
		for(int i=0 ; i<input.length() ; i++) {
			if(Character.isLetter(input.charAt(i)) || Character.isDigit(input.charAt(i))) {
				modifiedInput += input.charAt(i);
			}
		}
		return modifiedInput;
	}
}

// Madam, in eden, i'm Adam
//Madam in elden
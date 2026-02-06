package sundayExceptionAssignment;

import java.util.Scanner;

public class EmailValidation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the email : ");
		String email = sc.nextLine();
		
		String str = email.substring(email.length()-4, email.length());
		boolean condition1 = email.contains("@");
		boolean condition2 = str.equals(".com");
		
		if(!condition1) {
			throw new InvalidEmailException("Missing '@'");
		}
		if(!condition2) {
			throw new InvalidEmailException("Wrong domain");
		}
		
		System.out.println("Email accepted");
	}
}

class InvalidEmailException extends RuntimeException{
	public InvalidEmailException(String str) {
		super(str);
	}
}

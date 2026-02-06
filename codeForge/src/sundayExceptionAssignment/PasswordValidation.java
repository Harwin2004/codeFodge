package sundayExceptionAssignment;

import java.util.Scanner;

public class PasswordValidation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the username : ");
		String username = sc.nextLine();
		System.out.print("Enter the password : ");
		String password = sc.nextLine();
		
		boolean condition1 = password.length() >= 8;
		boolean condition2 = password.matches(".*[0-9].*");
		boolean condition3 = password.matches(".*[A-Z].*");
		boolean condition4 = password.matches(".*[^0-9A-Za-z].*");
		
		if (!condition1) {
		    throw new WeakClassException("Weak Password => password length must be at least 8");
		}

		if (!condition2) {
		    throw new WeakClassException("Weak Password => password must contain a number");
		}

		if (!condition3) {
		    throw new WeakClassException("Weak Password => password must contain an uppercase letter");
		}

		if (!condition4) {
		    throw new WeakClassException("Weak Password => password must contain a special character");
		}

		System.out.println("Strong password");

	}
}

class WeakClassException extends RuntimeException{
	public WeakClassException(String str) {
		super(str);
	}
}

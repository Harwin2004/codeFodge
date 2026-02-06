package sundayExceptionAssignment;

import java.util.*;

public class AgeValidation {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the age => ");
		int age=sc.nextInt();
		if(age>=18){
			System.out.println("Eligible");
		}else{
			throw new InvalidAgeException("Not Eligible");
		}
	}
}
class InvalidAgeException extends RuntimeException{
	InvalidAgeException(String str){
		super(str);
	}
}

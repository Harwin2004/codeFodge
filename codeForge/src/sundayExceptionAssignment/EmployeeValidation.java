package sundayExceptionAssignment;

import java.util.Scanner;

public class EmployeeValidation {
	public static void main(String[] args) {
		Employee e1 = new Employee().getInfo();
	}
}


class Employee{
	
	String name;
	int age;
	double salary;
	
	Employee getInfo() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the name :");
		name = sc.nextLine();
		
		System.out.print("Enter the age:");
		age = sc.nextInt();
		if(age < 17) {
			throw new InvalidAgeException("You are Minor");
		}
		
		System.out.print("Enter the salary");
		salary = sc.nextInt();
		if(salary < 0) {
			throw new NegativeSalaryException("Salary can not be negative");
		}
		
		return this;
	}
}

class NegativeSalaryException extends RuntimeException{
	public NegativeSalaryException(String str) {
		super(str);
	}
}

class InvalidEmployeeAgeException extends RuntimeException{
	public InvalidEmployeeAgeException(String str) {
		super(str);
	}
}
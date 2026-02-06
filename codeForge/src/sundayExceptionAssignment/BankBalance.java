package sundayExceptionAssignment;

import java.util.Scanner;

public class BankBalance {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double balance = 10000;
		System.out.print("Enter the withdraw amount : ");
		double withdrawAmount = sc.nextInt();
		
		if(withdrawAmount > balance) {
			throw new InsufficientBalanceException("Insufficient balance in your account");
		}else {
			balance -= withdrawAmount;
			System.out.println(balance);
		}
	}
}

class InsufficientBalanceException extends RuntimeException{
	public InsufficientBalanceException(String str) {
		super(str);
	}
}

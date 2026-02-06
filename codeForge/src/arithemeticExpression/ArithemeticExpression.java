package arithemeticExpression;

import java.util.Scanner;

public class ArithemeticExpression {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter A and B value => ");
			int a = sc.nextInt();
			int b = sc.nextInt();
			int c = sc.nextInt();
			switch(c) {
				case 1:
					System.err.println(a+b);
					break;
				case 2:
					System.out.println(a-b);
					break;
				case 3:
					System.out.println(a*b);
					break;
				case 4:
					System.out.println(a/b);
					break;
				case 5:
					System.out.println(a%b);
				case 6:
					System.exit(1);
			}
		}
	}
}

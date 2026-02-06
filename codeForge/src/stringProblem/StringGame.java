package stringProblem;

import java.util.Scanner;

public class StringGame {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the lenght of the array : ");
		int n = sc.nextInt();
		sc.nextLine();
		String[] str = new String[n];
		
		for(int i=0 ; i<n; i++) {
			str[i] = sc.nextLine();
		}
		
		System.out.print("Enter thr character : ");
		char ch = sc.nextLine().toLowerCase().charAt(0);
		
		
		for(int i=0; i<n ; i++) {
			char firstLetter = str[i].toLowerCase().charAt(0);
			if(ch == firstLetter) {
				System.out.println(str[i]);
			}
		}
	}
}
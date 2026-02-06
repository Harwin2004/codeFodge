package stringProblem;

import java.util.Arrays;
import java.util.Scanner;


public class StringCompare {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String str1 = sc.nextLine();
		String str2 = sc.nextLine();
		
		String[] arr1 = str1.split("");
		Arrays.sort(arr1);
		
		String[] arr2 = str2.split("");
		Arrays.sort(arr2);
		
	}
}

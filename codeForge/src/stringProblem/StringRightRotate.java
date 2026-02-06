package stringProblem;

import java.util.Arrays;
import java.util.Scanner;

public class StringRightRotate {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the lenght of the array : ");
		int n = sc.nextInt();
		sc.nextLine();
		String[] str = new String[n];
		
		for(int i=0 ; i<n; i++) {
			str[i] = sc.nextLine();
		}
		
		System.out.println("Enter the number of times to rotate : ");
		int times = sc.nextInt();
		
		int last = n -1;
		for(int i=0 ; i<times ; i++) {
			String temp = str[last];
			
			for(int j=last ; j>0 ; j--) {
				str[j] = str[j-1];
			}
			str[0] = temp;
		}
		
		System.out.println(Arrays.toString(str));
	}
}

package stringProblem;

import java.util.Scanner;

public class StringRotateCheck {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the String 1 : ");
		String s1 = sc.nextLine();
		
		System.out.print("enter the String 2 : ");
		String s2 = sc.nextLine();
		
		System.out.println((s1+s1).contains(s2));
		
		String[] str = s1.split("");
		int times = str.length;
		
		int last = times -1;
		boolean flag = false;
		for(int i=0 ; i<times ; i++) {
			String temp = str[last];
			
			for(int j=last ; j>0 ; j--) {
				str[j] = str[j-1];
			}
			str[0] = temp;
			
			String temp2 = String.join("", str);
			if(temp2.equals(s2)) {
				flag = true;
			}
			
		}
		System.out.println(flag);
	}
}

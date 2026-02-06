package stringProblem;

import java.util.Arrays;

public class StringBijectionPatten {
	public static void main(String[] args) {
		String patten = "abab";
		String input = "cat rat bat rap";
		
		String[] data = input.split(" ");
		char[] arr = patten.toCharArray();
		
		if(data.length == arr.length) {
			for(int i=0 ; i< data.length-1; i++) {
				boolean condition1 = data[i].equals(data[i+1]);
				boolean condition2 = arr[i] == arr[i+1];
				
				if(!(condition1 == condition2)) {
					System.out.println("false ");
					System.exit(1);
				}
			}
		}else {
			System.out.println("must be same length");
		}
		
		System.out.println("true");
	}
}

//
//System.out.println(data[i] + "==" + data[i+1] + " => " + condition1);
//System.out.println(arr[i] + "==" + arr[i+1] + " => " + condition2);
//System.out.println();
//System.out.println();
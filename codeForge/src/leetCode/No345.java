package leetCode;

import java.util.Arrays;

public class No345 {
	public static void main(String[] args) {
		String s = "IceCreAm";
		char input[] = s.toCharArray();
		
		int i=0;
		int j=s.length() -1;
		while(i<j) {
			System.out.println(i + ", " + j);
			char ch1 = Character.toLowerCase(input[i]);
			char ch2 = Character.toLowerCase(input[j]);
			
			boolean condition1 = ch1 == 'a' || ch1 == 'e' || ch1 == 'i' || ch1 == 'o' || ch1 =='u';
			boolean condition2 = ch2 == 'a' || ch2 == 'e' || ch2 == 'i' || ch2 == 'o' || ch2 =='u';
			
			if(condition1 && condition2) {
				char temp = input[i];
				input[i] = input[j];
				input[j] = temp;
				i++;
				j--;
			}
			System.out.println(Arrays.toString(input));
			if(!condition1) i++;
			if(!condition2) j--;
			
		}
		
		System.out.println(new String(input));
		
	}
}
//sucessfull
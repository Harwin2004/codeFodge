package leetCode;

import java.util.Arrays;

public class No66 {
	public static void main(String[] args) {
		int[] digits = {9,8,7,6,5,4,3,2,1,0};
		
		long number = 0;
		for(int i=0 ; i<digits.length ; i++) {
			number=number*10+digits[i];
			//System.out.println(digits[i] + " => " + number);
		}
		
		System.out.println(number);
		number++;
		int length = (number+"").length();
		//System.out.println(number + " => " +length);
		
		int[] result = new int[length];
		int index = length-1;
		while(number !=0) {
			int digit = (int) (number%10);
			result[index--] = digit;
			number/=10;
		}
		
		System.out.println(Arrays.toString(result));
	}
}
//Failed
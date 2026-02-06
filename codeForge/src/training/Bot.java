package training;

import java.util.Arrays;

public class Bot {
	public static void main(String[] args) {
		int a = -5;
		int b = 10;
		int c = -2;
		int d = 0;
		int result = 0;
		
		if(a < 0) result +=a;
		if(b < 0) result +=b;
		if(c < 0) result +=c;
		if(d < 0) result +=d;
		
		System.out.println(result);
		
		int[] number = {1,2,3,4,5,6,7,8,9};
		Integer[] Wrapper = Arrays.stream(number).boxed().toArray(Integer[] :: new);
	}
}

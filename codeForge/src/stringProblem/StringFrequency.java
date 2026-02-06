package stringProblem;

import java.util.Arrays;

public class StringFrequency {
	public static void main(String[] args) {
		String str[] = {"hello", "world", "chat", "hello", "world", "hello","world"};
		Arrays.sort(str);
		System.out.println(Arrays.toString(str));
		
		int highestIndex = 0;
		int highestRepeatence = 0;
		for(int i=0 ; i<str.length ; i++) {
			int repeatence = 0;
			if(str[i] != null) {
				for(int j=i+1 ; j<str.length ; j++) {
					if(str[j] != null && str[i] == str[j]) {
						repeatence++;
						str[j] = null;
					}
				}
			}
			System.out.println(repeatence);
			
			
			if(highestRepeatence < repeatence) {
				highestIndex = i;
				highestRepeatence = repeatence;
			}
		}
		
		System.out.println(str[highestIndex]);
		
	}
}
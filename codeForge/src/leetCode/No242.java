package leetCode;

import java.util.Arrays;

public class No242 {
	public static void main(String[] args) {
		String input = "anagram";
		String t = "nagaram";
		
		System.out.println(isAnagram(input, t));
		
	}
	
	static boolean isAnagram(String input, String t) {
		char arr1[] = input.toCharArray();
		char arr2[] = t.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		System.out.println(Arrays.toString(arr1) + "\n" + Arrays.toString(arr2));
		
		if(arr1.length != arr2.length) return false;
		
		for(int i=0 ; i<arr1.length ; i++) {
			if(arr1[i] != arr2[i]) {
				return false;
			}
		}
		
		return true;
	}
}
//sucessfull
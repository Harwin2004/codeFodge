package stringProblem;

public class StringFunction {
	
	
	public static String reverse(String input) {
		String reverse = "";
		int lastElement = input.length();
		for(int i=0 ; i<lastElement; i++) {
			reverse += input.charAt(lastElement -1 -i);
		}
		return reverse;
	}
	
	public static boolean isPalidrome(String input, String reverseInput) {
		if(input.equals(reverseInput)) {
			return true;
		}
		return false;
	}
}

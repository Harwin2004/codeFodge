package stringProblem;

public class OddIntegerCount {
	public static void main(String[] args) {
		String input = "2030100";
		int length = input.length();
		
		for(int i=length-1 ; i>=0 ; i--) {
			if(input.charAt(i) % 2 != 0) {
				System.out.println(input);
				return;
			}else {
				input = input.substring(0,i);
			}
		}
	}
}

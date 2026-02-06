package stringProblem;

public class RunLengthEncoding {
	public static void main(String[] args) {
		String str = "AABBAAC";
		String output = "";
		
		int count = 0;
		
		for(int i=0 ; i<str.length() ; i++) {
			count++;
			if(i == str.length() -1) {
				output += count + "" + str.charAt(i);
			}else if(str.charAt(i) != str.charAt(i+1)) {
				output += count + "" + str.charAt(i);
				count = 0;
			}
		}
		System.out.println(output);
	}
}
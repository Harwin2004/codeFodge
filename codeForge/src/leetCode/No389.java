package leetCode;

public class No389 {
	public static void main(String[] args) {
		String s = "abcd";
		String t = "abcde";
		
		StringBuilder str = new StringBuilder(t);
		
		
		for(int i=0 ; i< t.length() ; i++) {
			if(!s.contains(str.charAt(i) + "")) {
				System.out.println(str.charAt(i));
				System.exit(1);
			}
		}
	}
}
//failed
package leetCode;

public class No844 {
	public static void main(String[] args) {
		String s = "ab##";
		String t = "c#d#";
		
		StringBuilder str1 = new StringBuilder();
		StringBuilder str2 = new StringBuilder();
		
		int length = s.length() > t.length() ? s.length() : t.length();
		for(int i=0 ; i<length ; i++) {
			if(i<s.length()) {
				if(s.charAt(i) == '#' && str1.length() != 0) str1.deleteCharAt(str1.length()-1);
				else if(s.charAt(i) != '#')str1.append(s.charAt(i));
			}
			if(i<t.length()) {
				if(t.charAt(i) == '#' && str2.length() != 0) str2.deleteCharAt(str2.length()-1);
				else if(t.charAt(i) != '#')str2.append(t.charAt(i));
			}
		}
		
		if(str1.toString().equals(str2.toString())) System.out.println(true);
		else System.out.println(false);
		
	}
}
//sucessfull
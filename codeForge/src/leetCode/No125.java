package leetCode;

public class No125 {
	public static void main(String[] args) {
		String s = "A man, a plan, a canal: Panama";
		
		
		System.out.println(isPalidrome(s));
		
		
	}
	
	public static boolean isPalidrome(String s) {
		String data = "";
		
		for(int i=0 ; i<s.length() ; i++) {
			char ch = s.charAt(i);
            ch = Character.toLowerCase(ch);
			if(Character.isAlphabetic(ch) || Character.isDigit(ch)) {
				data += ch;
			}
		}
		for(int i=0 ; i< data.length() ; i++) {
			char first = data.charAt(i);
			char last = data.charAt(data.length() -1-i);
			if(first != last) {
				return false;
			}
		}
		return true;
	}
}
//sucessfull
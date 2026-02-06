package leetCode;

public class No3136 {
	public static void main(String[] args) {
		String word = "UuE6";
		
		boolean conditon1 = true;   // is a a letter or a number
		boolean conditon3 = false;   // is a vowel
		boolean conditon4 = false;   // is a consonant
		boolean conditon5 = false;   // length is more than three
		String vowel = "aeiouAEIOU";
        String consonant = "bcdfghjklmnpqrstvwxyzBCDFGHJKLMNPQRSTVWXYZ";
		
		if(word.length() >=3) conditon5 = true;
		
		for(int i=0 ; i<word.length() ; i++) {
			char ch = word.charAt(i);
			if(!Character.isLetterOrDigit(ch)) conditon1 = false;
			if(vowel.contains(ch+"")) conditon3 = true;
			if(consonant.contains(ch+"")) conditon4 = true;
		}
		
		if(conditon1 && conditon3 && conditon4 && conditon5) System.out.println(true);
		else System.out.println(false);
		
	}
}
//sucessfull
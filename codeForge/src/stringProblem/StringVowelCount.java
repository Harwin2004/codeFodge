package stringProblem;

public class StringVowelCount {
	public static void main(String[] args) {
		String s1 = "hello";
		s1 = s1.toLowerCase();
		int vowel = countVowel(s1);
		System.out.println(vowel);
		
		int consonant = countVowel(s1);
		System.out.println(consonant);
	}
	
	public static int countVowel(String s) {
		int vowel = 0;
		for(int i=0 ; i<s.length() ; i++) {
			if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u') {
				vowel++;
			}
		}
		return vowel;
	}
	
	public static int countConsonant(String s) {
		int consonant = 0;
		for(int i=0 ; i<s.length() ; i++) {
			if(s.charAt(i) != 'a' || s.charAt(i) != 'e' || s.charAt(i) != 'i' || s.charAt(i) != 'o' || s.charAt(i) != 'u') {
				consonant++;
			}
		}
		return consonant;
	}
}

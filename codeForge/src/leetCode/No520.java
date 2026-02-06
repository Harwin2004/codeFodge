package leetCode;

public class No520 {
	public static void main(String[] args) {
		String word = "Hrwin";
		
		System.out.println(check(word));
	}
	
	static boolean check(String word) {
		if (word.equals(word.toLowerCase())) return true;
		if (word.equals(word.toUpperCase())) return true;
		if (word.substring(1, word.length()).equals(word.substring(1, word.length()).toLowerCase())) return true;
		return false;
	}
}
//sucessfull
package leetCode;

public class No557 {
	public static void main(String[] args) {
		String s = "Let's take LeetCode contest"; // s'teL ekat edoCteeL tsetnoc
		
		String str[] = s.split(" ");
		String result = "";
		for(String s1: str) {
			for(int i=s1.length()-1 ; i>=0 ; i--) {
				result += s1.charAt(i);
			}
			result+=" ";
		}
		System.out.println(result.substring(0, result.length()-1));
	}
}
//sucessfull
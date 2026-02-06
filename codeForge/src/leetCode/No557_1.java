package leetCode;

public class No557_1 {
	public static void main(String[] args) {
		String s = "Let's take LeetCode contest"; // s'teL ekat edoCteeL tsetnoc
		
		String str[] = s.split(" ");
		String result = "";
		for(int i=0 ; i<str.length ; i++) {
			result += new StringBuilder(str[i]).reverse().toString() + " ";
		}
		System.out.println(result.trim());
	}
}
//sucessfull
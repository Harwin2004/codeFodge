package leetCode;

public class No8 {
	public static void main(String[] args) {
		String s = "        -42";
		
		s = s.trim();
		System.out.println(s);
		int sign = 1;
		if(s.charAt(0) == '-') {
			s= s.substring(sign,s.length());
			sign *= -1;
		}
		long value = Long.parseLong(s);
		
		System.out.println(value * sign);
	}
}

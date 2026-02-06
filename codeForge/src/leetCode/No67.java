package leetCode;

public class No67 {
	public static void main(String[] args) {
		String s1 = "1010";
		String s2 = "1011";
		String result = "";
		String temp = "";
		int carry = 0;
		int diff = s1.length() - s2.length();
		diff = diff <0 ?-1 * diff : diff;
		
		for(int i=0 ; i< diff ; i++) {
			temp+="0";
		}
		
		if(s1.length() >= s2.length()) {
			s2 = temp + s2;
			System.out.println("hi");
		}else if(s1.length() < s2.length()){
			s1 = temp + s1;
		}
		
		System.out.println(temp);
		System.out.println(s1);
		System.out.println(s2);
		
		for(int i=s1.length()-1 ; i>=0 ; i--) {
			int sum = add(s1.charAt(i), s2.charAt(i)) + carry;
			System.out.println(sum);
			if(sum == 0) {
				result = "0" + result;
				carry = 0;
			}else if(sum == 1) {
				result = "1" + result;
				carry = 0;
			}else if(sum ==2){
				result = "0" + result;
				carry = 1;
			}else {
				result = "1" + result;
				carry = 1;
			}
		}
		if(carry == 1) {
			result = "1" + result;
		}
		
		System.out.println(result);
	}
	
	static int add(char s1, char s2) {
		if(s1 == '0' && s2 == '0') {
			return 0;
		}else if(s1 == '1' && s2 == '1') {
			return 2;
		}else {
			return 1;
		}
	}
}
//sucessfull
package leetCode;

public class No415 {
	public static void main(String[] args) {
		String num1 = "99";
		String num2 = "123";
		
		if(num2.length() > num1.length()) {
			while(num2.length() > num1.length()) {
				num1 = "0" + num1; 
			}
		}else if(num1.length() > num2.length()) {
			while(num1.length() > num2.length()) {
				num2 = "0" + num2;
			}
		}
		System.out.println("num1 -> " + num1);
		System.out.println("num2 -> " + num2);
		
		int i=num1.length()-1;
		int j=num2.length()-1;
		int carry = 0;
		String result = "";
		while(i != -1) {
			int last1 = Integer.parseInt(num1.charAt(i) + "");
			int last2 = Integer.parseInt(num2.charAt(i) + "");
			
			int sum = last1 + last2 + carry;
			carry = 0;
			if((sum + "").length() != 1) {
				carry = 1;
				sum -=10;
			}
			result =sum + result;
			i--;
			j--;
			System.out.println("sum -> " + sum);
			System.out.println("i -> " + i);
			System.out.println("j -> " + j);
			System.out.println("carry -> " + carry);
			System.out.println();
		}
		if(carry == 1) result = "1" + result;
		System.out.println(result);
	}
}
//sucessfull
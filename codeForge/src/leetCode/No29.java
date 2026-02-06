package leetCode;

public class No29 {
	public static void main(String[] args) {
		int divident = -2147483648;
		int divisor = -1;
		int count = 0;
		
		
		boolean signDivident = divident >= 0;
		boolean signDivisor = divisor >= 0;
		boolean sign = signDivident == signDivisor ? false : true;
		
		long a = Math.abs((long)divident);
		long b = Math.abs((long)divisor);
		
		while(a >= b) {
			a -= b;
			count++;
		}
		
		if(sign) count *= -1;
		System.out.println(count);
		System.out.println(signDivident);
		System.out.println(signDivisor);
		System.out.println(sign);
	}
}
//failed
package leetCode;

public class No762 {
	public static void main(String[] args) {
		int start = 6;
		int end = 10;
		
		int count = 0;
		for(int i=start ; i<=end ; i++) {
			int n = sum(Integer.toBinaryString(i));
			
			if(isPrime(n)) {
				count++;
				System.out.println(i);
			}
		}
		
		System.out.println(count);
		System.out.println(isPrime(10));
	}
	
	static boolean isPrime(int n) {
		
		if(n == 1) return false;
		for(int i=2 ; i<n ; i++) {
			if(n % i == 0) return false;
		}
		return true;
	}
	
	static int sum(String s) {
		int sum = 0;
		for(char ch : s.toCharArray()) {
			if(ch == '1') sum++;
		}
		
		return sum;
	}
}
//sucessfull
package leetCode;

public class No202 {
	public static void main(String[] args) {
		int n = 1111111;
		
		
		System.out.println(check(n));
	}
	
	static boolean check(int n) {
		int sum = 0;
		while(sum != 1) {
			
			while(n != 0) {
				int digit = n % 10;
				sum+= (digit * digit);
				n/=10;
				System.out.println(n + ", " +  digit + ", " + sum);
				
			}
			if(sum == 1 || sum == 7) {
				return true;
			}else if(sum < 10) {
				return false;
			}
			n = sum;
			sum = 0;
		}
		return false;
	}
}
//sucessfull
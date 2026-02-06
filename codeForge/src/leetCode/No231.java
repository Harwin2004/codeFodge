package leetCode;

public class No231 {
	public static void main(String[] args) {
		int n = 0;
		System.out.println(isPowerOfTwo(n));
	}
	
	 static public boolean isPowerOfTwo(int n) {

		if (n == 0) return false;
		while(n%2 == 0) {
			n/=2;
		}
		if(n == 1) {
			return true;
		}else {
			return false;
		}
	}
}
//sucessfull
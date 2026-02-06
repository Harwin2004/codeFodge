package leetCode;

public class No326 {
	public static void main(String[] args) {
		int n = 1;
		if(n == 0) {
			System.out.println(true);
			System.exit(1);
		}
		while(n%3 == 0) {
			n/=3;
		}
		if (n==1) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
	}
}
//sucessfull
package leetCode;

public class No342 {
	public static void main(String[] args) {
		int n = 16;
		
		while(n%4 == 0) {
			n/=4;
		}
		System.out.println(n);
		if(n == 1) {
			System.out.println(true);
		}else{
			System.out.println(false);
		}
	}
}
//sucessfull
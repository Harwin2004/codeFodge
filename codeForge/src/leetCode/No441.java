package leetCode;

public class No441 {
	public static void main(String[] args) {
		int n = 1;
		
		int i = 0;
		int count = 1;
		while (0<n) {
			n -= count;
			count++;
			System.out.println(n);
			
			if(n>=0) i++;
			
			if(n<=0) {
				System.out.println();
				System.out.println(i);
				System.exit(1);
			}
			
		}
	}
}
//sucessfull
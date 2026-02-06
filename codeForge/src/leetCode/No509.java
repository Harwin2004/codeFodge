package leetCode;

public class No509 {
	public static void main(String[] args) {
		int n = 5;
		int a = 0;
		int b = 1;
		
//		System.out.println(a);
//		System.out.println(b);
		
		for(int i=1 ; i<n ; i++) {
			int temp = b;
			b = b+a;
			a= temp;
			
		}
		
		System.out.println(b);
	}
}
//sucessfull
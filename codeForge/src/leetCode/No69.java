package leetCode;

public class No69 {
	public static void main(String[] args) {
		int x = 8;
		int i=0;
		while(true) {
			if(i*i == x) {
				System.out.println(i);
				System.exit(1);
			}else if(i*i > x) {
				System.out.println(i-1);
				System.exit(1);
			}
			i++;
		}
	}
}
//failed
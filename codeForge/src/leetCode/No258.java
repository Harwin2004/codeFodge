package leetCode;

public class No258 {
	public static void main(String[] args) {
		int num = 38;
		
		int sum = 99;
		while(sum >=10) {
			sum = 0;
			while(num != 0) {
				int digit = num % 10;
				sum+=digit;
				num/=10;
			}
			num = sum;
			
		}
		System.out.println(sum);
	}
}
//sucessfull
package leetCode;

public class No507 {
	public static void main(String[] args) {
		int num = 28;
		
		if(num%2!=0) System.out.println(false); 
		int sum = 0;
		for(int i=1 ; i<=num/2 ; i++) {
			if(num%i == 0) sum+=i;
		}
		if(num == sum) System.out.println("perfect number");
		else System.out.println("not perfect number");
	}
}

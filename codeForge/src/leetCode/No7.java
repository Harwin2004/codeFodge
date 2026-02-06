package leetCode;

public class No7 {
	public static void main(String[] args) {
		int x = 1534236469;
		
		long rev = 0;
        while(x != 0){
            int digit = x%10;
            rev = rev*10 + digit;
            x/=10;
        }
        
        System.out.println(rev >= Integer.MIN_VALUE && rev <= Integer.MAX_VALUE ? rev : 0);
		
		
	}
}
//sucessfull
package leetCode;

public class No171 {
	public static void main(String[] args) {
		String columnTitle = "FXSHRXW"; // 2147483647
		int sum = 0;
		int multiplier = 0;
		
		for(int i=columnTitle.length()-1 ; i>=0 ; i--) {
			char ch = columnTitle.charAt(i);
			
			sum += (int)Math.pow(26, multiplier) * (ch - 'A' + 1);
			System.out.println("(" + multiplier + " * 26)(" + (multiplier * 26) + ") * (" + ch + " - " + 'A' + ")(" + (ch - 'A' + 1) + ") => " + sum);
			multiplier++;
		}
	}
}
//sucessfull
package leetCode;

public class No680 {
	public static void main(String[] args) {
		String s = "cbbcc";
		
		StringBuilder str = new StringBuilder(s).reverse();
		
		if(s.equals(str.toString())) {
			System.out.println(true);
			System.exit(1);
		}
		int length = str.length();
		for(int i=0 ; i<length/2 ; i++) {
			if(str.charAt(i) != str.charAt(length-1-i)) {
				String temp1 = new StringBuilder(s).deleteCharAt(i).toString();
				String temp2 = new StringBuilder(s).deleteCharAt(i).reverse().toString();
				String temp3 = new StringBuilder(s).deleteCharAt(length-1-i).toString();
				String temp4 = new StringBuilder(s).deleteCharAt(length-1-i).reverse().toString();
				
				if(temp1.equals(temp2) || temp3.equals(temp4)) {
					System.out.println(true);
					System.exit(1);
				}
				
			}
		}
		System.out.println(false);
	}
}
//timeLimitExceed
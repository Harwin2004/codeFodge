package leetCode;

public class No680_1 {
	public static void main(String[] args) {
		String s = "abcdefghhgfecba";
		
		int i=0;
		int j=s.length()-1;
		boolean flag = true;
		String subString = "";
		
		while(i<j) {
			if(s.charAt(i) != s.charAt(j)) {
				subString = s.substring(i, j+1);
				flag = false;
				break;
			}
			i++;
			j--;
		}
		if(flag) System.out.println(true);
		System.out.println();
		
		System.out.println(subString);
		
		int a = 0;
		int b = 1;
		int c = subString.length()-2;
		int d = subString.length()-1;
		boolean flag1 = true;
		boolean flag2 = true;
		
		for(i=0 ; i<subString.length()/2 ; i++) {
			if(flag1 && subString.charAt(a) != subString.charAt(c)) {
				flag1 = false;
				
			}
			if(flag2 && subString.charAt(b) != subString.charAt(d)) {
				flag2 = false;
			}
			a++;b++;
			c--;d--;
		}
		
		if(flag1 || flag2) System.out.println(true);
		else System.out.println(false);
	}
}
//sucessfull
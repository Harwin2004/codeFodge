package leetCode;

public class No693 {
	public static void main(String[] args) {
		int n = 5;
		
		String binary = Integer.toBinaryString(n);
		System.out.println(binary);
		
		char ch = binary.charAt(0) == '1' ? '0' : '1';
		System.out.println(ch);
		for(int i=0 ; i<binary.length() ; i++) {
			if(ch == binary.charAt(i)) {
				System.out.println(false);
				System.exit(1);
			}else {
				ch = binary.charAt(i);
			}
		}
		
		System.out.println(true);
	}
}
//sucessfull
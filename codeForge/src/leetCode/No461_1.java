package leetCode;

public class No461_1 {
	public static void main(String[] args) {
		int x = 1;
		int y = 4;
		
		int a = x^y;
		String binary = Integer.toBinaryString(a);
		System.out.println(binary);
		int count =0;
		for(int i=0 ; i< binary.length() ; i++) {
			if(binary.charAt(i) == '1') count++;
		}
		System.out.println(count);
	}
}
//sucessfull
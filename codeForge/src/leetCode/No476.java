package leetCode;

public class No476 {
	public static void main(String[] args) {
		int num = 4;
		String binary = Integer.toBinaryString(num);
		System.out.println(binary);
		if(binary.charAt(binary.length()-1) == '1') {
			binary = Integer.toBinaryString(num+1);
			if (binary.charAt(0) == '1') {
				binary = "0" + binary.substring(1,binary.length());
			}
		}
		System.out.println(binary);
		int result = Integer.parseInt(binary, 2);
		System.out.println(result);
	}
}
//failed
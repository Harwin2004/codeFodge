package leetCode;

public class No868 {
	public static void main(String[] args) {
		int n = 153;
		
		String binary = Integer.toBinaryString(n);
		System.out.println(binary);
		
		int max = 0;
		int i=0;
		int j=1;
		while(j<binary.length()) {
			if(binary.charAt(j) != '0') {
				System.out.println("i -> " + i);
				System.out.println("j -> " + j);
				System.out.println();
				max = Math.max(max, j-i);
				i=j;
			}
			j++;
		}
		System.out.println(max);
	}
}
//sucessfull
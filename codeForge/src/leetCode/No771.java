package leetCode;

public class No771 {
	public static void main(String[] args) {
		String jewels = "aA";
		String stones = "aAAbbbb";
		
		int count = 0;
		for(char ch : stones.toCharArray()) {
			if(jewels.contains(ch + "")) count++;
		}
		
		System.out.println(count);
	}
}
//sucessfull
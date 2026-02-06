package leetCode;

public class No405 {
	public static void main(String[] args) {
		int n= 26;
		System.out.println(toHex(n));
	}
	
	static String toHex(int num) {
		long n = num;
		String data[] = {
				"0", "1", "2" ,"3" ,"4" , "5", "6", "7",
				"8", "9", "a", "b", "c", "d", "e", "f"
		};
		StringBuilder result = new StringBuilder();
		
		if(n<0) n += 4294967296L;
        if(n == 0) return "0";
		
		while(n!=0) {
			//System.out.println(n%16);
			result.append(data[(int) (n%16)]);
			System.out.println(result);
			n/=16;
		}
		return result.reverse().toString();
	}
}
//sucessfull
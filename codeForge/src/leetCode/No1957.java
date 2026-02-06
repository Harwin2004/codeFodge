package leetCode;

public class No1957 {
	public static void main(String[] args) {
		String s = "leeetcode";
		
		char str[] = s.toCharArray();
		char prev = ' ';
		int count = 0;
		String result = "";
		for(char ch : str) {
			if(prev == ch )  {
				if(++count >=2) continue;
			}else count = 0;
			prev = ch;
			result +=ch;		
		}
		
		System.out.println(result);
	}
}
//sucessfull
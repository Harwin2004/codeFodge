package leetCode;

public class No1859 {
	public static void main(String[] args) {
		String s = "is2 sentence4 This1 a3";
		
		String s1[] = s.split(" ");
		
		String result[] = new String[s1.length];
				
		for(String str : s1) {
			char ch = str.charAt(str.length() -1);
			int digit = Integer.parseInt(ch +"");
			result[digit-1] = str.substring(0,str.length()-1);			
		}
		
		System.out.println(String.join(" ", result));
	}
}

//sucessfull
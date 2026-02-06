package leetCode;

public class No824 {
	public static void main(String[] args) {
		String s = "I speak Goat Latin";
		
		String str[] = s.split(" ");
		
		for(int i=0 ; i<str.length ; i++) {
			StringBuilder s1 = new StringBuilder(str[i]);
			System.out.println(s1.toString());
			if(!"aeiouAEIOU".contains(s1.charAt(0)+"")) {
				s1.append(s1.charAt(0));
				s1.deleteCharAt(0);
			}
			s1.append("ma");
			int count = i+1;
			while(count !=0) {
				s1.append('a');
				count--;
			}
			str[i] = s1.toString();
		}
		
		String result = String.join(" ", str);
		System.out.println(result);
	}
}
//sucessfull
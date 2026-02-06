package leetCode;

public class No461 {
	public static void main(String[] args) {
		int x = 1;
		int y = 4;
		
		String a = Integer.toBinaryString(x).replace(' ', '0');
		String b = Integer.toBinaryString(y).replace(' ', '0');
		
		String length = "%";
		if(a.length() > b.length()) {
			length += a.length() +"s";
			b = String.format(length, b).replace(' ', '0');
		}else if(b.length() > a.length()) {
			length += b.length() + "s";
			a = String.format(length, a).replace(' ', '0');;
		}
		
		System.out.println(a);
		System.out.println(b);
		int count = 0;
		for(int i=0 ; i<a.length() ; i++) {
			if(a.charAt(i) != b.charAt(i)) {
				count++;
			}
		}
		System.out.println(count);
	}
}
//sucessfull
package leetCode;

public class No748 {
	public static void main(String[] args) {
		String licensePlate = "1s3 PSt";
		String words[] = {"step","steps","stripe","stepple"};
		
		licensePlate = licensePlate.toLowerCase();
		int min = Integer.MAX_VALUE;
		int index = 0;
		int minLength = Integer.MAX_VALUE;
		for(int i=0 ; i<words.length ; i++) {
			
			StringBuilder str = new StringBuilder(licensePlate);
			String word = words[i].toLowerCase();
			
			for(int j=0 ; j<word.length() ; j++) {
				
				String ch = word.charAt(j) + "";
				if(str.toString().contains(ch)) {
					
					str.deleteCharAt(str.indexOf(ch));
				}
			}
			if(str.length() <= min && word.length() <= minLength) {
				minLength = word.length();
				min = str.length();
				if(str.length() < min) index = i;
				System.out.println(word);
				System.out.println(str.toString());
				System.out.println(str.length());
				System.out.println();
			}
			
		}
		
		System.out.println(words[index]);
		System.out.println(min);
	}
}
//failed
package leetCode;

public class No917 {
	public static void main(String[] args) {
		String s = "Test1ng-Leet=code-Q!";  // Qedo1ct-eeLg=ntse-T!
		
		int i=0;
		int j = s.length()-1;
		
		char chars[] = s.toCharArray();
		
		
		while(i<j) {
			if(Character.isAlphabetic(chars[i]) && Character.isAlphabetic(chars[j])) {
				System.out.println("hi");
				char temp = chars[i];
				chars[i] = chars[j];
				chars[j] = temp;
				i++;j--;
			}
			if(!Character.isAlphabetic(chars[i])) i++;
			if(!Character.isAlphabetic(chars[j])) j--;
			System.out.println("i -> " + i);
			System.out.println("j -> " + j);
			System.out.println();
		}
		
		StringBuilder result = new StringBuilder();
		for(char ch : chars) result.append(ch);
		
		System.out.println(result);
	}
}
//sucessfull
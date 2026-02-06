package leetCode;

public class No744 {
	public static void main(String[] args) {
		char letter[] = {'c','f','j'};
		char target = 'c';
		
		System.out.println(isGreater(letter, target));
	}
	
	static char isGreater(char letter[] ,char target) {
		for(int i=0 ; i<letter.length ; i++) {
			if(letter[i] > target) return letter[i];
		}
		
		return letter[0];
	}
}
//sucessfull
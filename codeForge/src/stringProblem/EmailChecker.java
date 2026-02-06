package stringProblem;

public class EmailChecker {
	public static void main(String[] args) {
		String[] email = {"avi@gmail.com", "nadesh_macha@gmail.com", "harwingmail.com", "dishin@gmail.com"};
		String[] domain = {"gmail.com", "yahoo.com", "hotmail.com"};
		int count = 0;
		
		for(String str: email) {
			if(str.contains("@")) {
				String[] arr = str.split("@");
				
				boolean condition1 = arr[0].matches("[a-z0-9]+");
				boolean condition2 = emailChecker(arr[1], domain);
				if(condition1 && condition2) {
					count++;
				}
			}
		}
		
		System.out.println(count);
	}
	
	public static boolean emailChecker(String s, String[] str) {
		for(String s1: str) {
			if(!s1.equals(s)) {
				return false;
			}
		}
		return true;
	}
}

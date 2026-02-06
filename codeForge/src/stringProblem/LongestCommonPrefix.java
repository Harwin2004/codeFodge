package stringProblem;

public class LongestCommonPrefix {
	public static void main(String[] args) {
		String[] str = {""};
		String output = "";
		boolean flag = true;
		int index = 0;
		
		while(flag) {
			output += str[0].charAt(index++);
			for(int i=0 ; i<str.length ; i++) {
				if(!str[i].startsWith(output)) {
					flag = false;
				}
			}
		}
		System.out.println(output.substring(0, output.length()-1));
		
		
	}
	
	public static boolean containsEmptyString(String[] arr) {
        for (String str : arr) {
            if (str.equals("")) {
                return true;
            }
        }
        return false;
    }
}

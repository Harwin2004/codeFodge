package stringProblem;

public class LastWord {
	public static void main(String[] args) {
		String data = "  i am a bad bad bad bad boy, i am a bad bad bad bad boy";
		
		int length = data.length();
		boolean flag1 = true;
		boolean flag2 = true;
		int start = 0;
		int end = length-1;
		
		for(int i=0 ; i< length ; i++) {
			if(Character.isWhitespace(data.charAt(i)) && flag1){
				start++;
			}else {
				flag1 = false;
			}
			if(Character.isWhitespace(data.charAt(length-1-i)) && flag2) {
				end--;
			}else {
				flag2 = false;
			}
		}
		
		data = data.substring(start,end+1);
		
		String substring = data.substring(data.lastIndexOf(" ") +1,data.length());
		
		System.out.println(substring);
	}
}

package leetCode;

public class No859 {
	public static void main(String[] args) {
		String s = "ab";
		String goal = "ab";
		
		StringBuilder str = new StringBuilder(s);
		
		int difference = 0;
		int index = 0;
		int arr[] = new int[2];
		for(int i =0 ; i<s.length() ; i++) {
			if(s.charAt(i) != goal.charAt(i)) {
				arr[index++] = i;
				difference++;
			}
		}
		if(difference>2) {
			System.out.println(false);
			System.exit(1);
		}else {
			System.out.println("hi");
			System.out.println(swap(str, arr[0], arr[1], goal));
		}
	}
	
	static boolean swap(StringBuilder str, int i, int j, String goal) {
		StringBuilder sb = new StringBuilder(str);
		char ch = sb.charAt(i);
		sb.setCharAt(i, sb.charAt(j));
		sb.setCharAt(j, ch);
		
		return sb.toString().equals(goal);
	}
}
//used chatGPT
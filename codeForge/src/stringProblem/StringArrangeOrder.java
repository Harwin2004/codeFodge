package stringProblem;

import java.util.Arrays;

public class StringArrangeOrder {
	public static void main(String[] args) {
		String[] str = {"apple","qwert", "level"};
		Arrays.sort(str);
		int length =1;
		int count = 0;
	
		while(count != str.length) {
			boolean flag = false;
			for(int i=0 ; i< str.length ; i++) {
				if(str[i] != null && str[i].length() == length) {
					System.out.print(str[i]+" ");
					flag = true;
					str[i] = null;
					count++;
				}
			}
			if(flag) {
				System.out.println();
			}
			length++;
		}
		System.out.println(Arrays.toString(str));
	}
}

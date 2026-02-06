package leetCode;

import java.util.Arrays;

public class No14 {
	public static void main(String[] args) {
		String strs[] = {"flower","flow","flight"};
		
		Arrays.sort(strs, (x,y) -> Integer.compare(x.length(), y.length()));
		System.out.println(Arrays.toString(strs));
		
		char initial[] = strs[0].toCharArray();
		String result = "";
		
		for(int i=0 ; i<initial.length ; i++) {
			boolean flag = true;
			
			for(int j=1 ; j<strs.length ; j++) {
				if(initial[i] != strs[j].charAt(i)) {
					flag = false;
					break;
				}
			}
			if(flag) result += initial[i];
			else break;
		}
		
		System.out.println(result);
	}
}
//sucessfull
package leetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class No830 {
	public static void main(String[] args) {
		String s = "abbxxxxzzzziii";
		
		List<List<Integer>> list = new ArrayList<>();
		
		int i=0;
		int j=0;
		while(j<s.length()-1) {
			System.out.println(j);
			if(s.charAt(j) != s.charAt(j+1)) {
				if(j-i >= 2) list.add(Arrays.asList(i,j));
				j++;
				i = j;
			}else j++;
		}
		System.out.println(i + " ," + j);
		if(i != j && j-i >= 2) list.add(Arrays.asList(i,j));
		
		System.out.println(list);
		
	}
}
//sucessfull
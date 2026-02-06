package leetCode;

import java.util.ArrayList;
import java.util.Arrays;

public class No414 {
	public static void main(String[] args) {
		int nums[] = {1,2};
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for(int a : nums) list.add(a);
		
		Integer n[] = list.stream().distinct().sorted((x,y) -> Integer.compare(y,x)).toArray(Integer[] :: new);
		
		System.out.println(Arrays.toString(n));
		
		int length = n.length < 3 ? 0 : 2;
		System.out.println(n.length + ", " + length);
		
		System.out.println(n[length]);
	}
}

//sucessfull
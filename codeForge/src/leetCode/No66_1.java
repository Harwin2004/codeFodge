package leetCode;

import java.util.ArrayList;
import java.util.Arrays;

public class No66_1 {
	public static void main(String[] args) {
		int[] digits = {9,9,9};
		
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for(int i:digits) {
			list.add(i);
		}

		int size = list.size()-1;
		int value = list.get(size);
		list.set(size, value+1);
		
		
		for(int i = list.size()-1 ; i>0 ; i--) {
			
			if(list.get(i) == 10) {
				list.set(i, 0);
				list.set(i-1, list.get(i-1)+1);
				
			}
		}
		if(list.get(0) == 10) {
			list.set(0, 0);
			list.addFirst(1);
		}
		
		size = list.size();
		int[] result = new int[size];
		System.out.println(size);
		
		int index= 0;
		for(Integer a: list) {
			result[index++] = a;
		}
		
		System.out.println(Arrays.toString(result));
		
		//System.out.println(list);
		
	}
}
//sucessfull
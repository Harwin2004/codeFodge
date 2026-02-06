package leetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class No599 {
	public static void main(String[] args) {
		String[] list1 = {"happy","sad","good"};
		String[] list2 = {"sad","happy","good"};
		
		ArrayList<String> list = new ArrayList<String>();
		ArrayList<Integer> index = new ArrayList<Integer>();
		int min = Integer.MAX_VALUE;
		
		for(int i=0 ; i<list1.length ; i++) {
			for(int j=0 ; j<list2.length ; j++) {
				if(list1[i].equals(list2[j])) {
					list.add(list1[i]);
					index.add((i + j));
					if(min> i+j) min = i+j;
				}
			}
		}
		System.out.println(list);
		System.out.println(index);
		System.out.println(min);
		String result = "";
		
		for(int i=list.size()-1 ; i>=0 ; i--) {
			if(index.get(i) == min) {
				result += list.get(i) +" ";
			}
		}
		System.out.println(Arrays.toString(result.trim().split(" ")));
	}
}
//sucessfull
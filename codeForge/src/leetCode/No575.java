package leetCode;

import java.util.HashSet;

public class No575 {
	public static void main(String[] args) {
		int candyType[] = {};
		
		HashSet<Integer> set = new HashSet<Integer>();
		for(int a:candyType) {
			set.add(a);
		}
		if(set.size() > candyType.length/2) System.out.println(candyType.length/2);
		else System.out.println(set.size());
	}
}
//sucessfull
package leetCode;

import java.util.HashSet;

public class No263 {
	public static void main(String[] args) {
		int n = -6;
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		int i = 2;
		
		while(n != 1) {
			if(n%i==0) {
				if(i != 2 || i != 3 || i != 5) set.add(i);
				n/=i;
				i = 1;
			}
			i++;
			System.out.println(set);
		}
		
		System.out.println(set);
		
		System.out.println(set.isEmpty());
		
		
	}
}
//failed
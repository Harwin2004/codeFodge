package leetCode;

import java.util.HashSet;

public class No495 {
	public static void main(String[] args) {
		int timeSeries[] = {1,4};
		int duration = 2;
		
		HashSet<Integer> set = new HashSet<Integer>();
		for(int a: timeSeries) {
			int start = a;
			int end = a + duration-1;
			while(start <= end) {
				set.add(start++);
			}
			System.out.println(set);
		}
		
		System.out.println(set.size());
	}
}
//sucessfull
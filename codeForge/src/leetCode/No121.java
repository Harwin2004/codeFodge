package leetCode;

import java.util.ArrayList;
import java.util.Collections;


public class No121 {
	public static void main(String[] args) {
		int input[] = {7,1,5,3,6,4};
		
		ArrayList<Integer> list= new ArrayList<Integer>();
		for(int a : input) {
			list.add(a);
		}
		
		int buy = list.indexOf(Collections.min(list));
		if(buy++ == list.size()-1) {
			System.out.println(0);
			System.exit(1);
		}
		
		int stock = max(list, buy);
		System.out.println(list);
		
		System.out.println("buy => " + buy);
		System.out.println("stock => " + stock);
		System.out.println(stock+buy -1 );
		
	}
	static int max(ArrayList<Integer> list, int index) {
		int max = Integer.MIN_VALUE;
		for(int i=index ; i<list.size() ; i++) {
			if (max < list.get(i)) {
				max = i;
			}
		}
		
		return max;
		
	}
}
//failed
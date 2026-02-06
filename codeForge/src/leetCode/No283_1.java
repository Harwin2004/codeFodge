package leetCode;

import java.util.ArrayList;

public class No283_1 {
	public static void main(String[] args) {
		int nums[] = {0,1,0,3,12};
		
		ArrayList<Integer> list = new ArrayList<>();
		
		int count = 0;
		for (int num : nums) {
		    if(num == 0) {
		    	count++;
		    }else {
		    	list.add(num);
		    }
		}
		while(count > 0) {
			list.add(0);
			count--;
		}
		
		
		System.out.println(list);
	}
}

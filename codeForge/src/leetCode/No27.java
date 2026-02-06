package leetCode;

import java.util.ArrayList;
import java.util.Arrays;

public class No27 {
	public static void main(String[] args) {
		int arr[] = {0,1,2,2,3,0,4,2};
		int val = 2;
		System.out.println(Arrays.toString(arr));
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for(int a: arr) list.add(a);
		
		int index = 0;
		int count = 0;
		for(int i=0 ; i<list.size() ; i++) {
			int value = list.get(i);
			if(val != value) arr[index++] = value;
			else count++;
		}
		
		System.out.println(Arrays.toString(arr));
		
		
	}
}

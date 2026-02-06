package leetCode;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class No26 {
	public static void main(String[] args) {
		int arr[] = {1};
		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		for(int a: arr) set.add(a);
		int index = 0;
		Iterator<Integer> iterate = set.iterator();
		while(iterate.hasNext()) {
			arr[index++] = iterate.next();
		}
		
		System.out.println(Arrays.toString(arr));
		System.out.println(set.size());
	}
}

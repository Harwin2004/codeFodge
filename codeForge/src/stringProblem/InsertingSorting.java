package stringProblem;

import java.util.Arrays;

public class InsertingSorting {
	public static void main(String[] args) {
		int arr[] = {8,7,6,5,4,3,2,1};
		
		for(int i=1 ; i<arr.length ; i++) {
			boolean flag = false;
			int key = arr[i];

			int j;
			for( j = i-1 ; j>=0 ; j--) {
				if (arr[j] > key) {
					arr[j+1] = arr[j];
					flag = true;

				}
			}
			if(flag) {
				arr[j+1] = key;
			}
		}
		
		System.out.println(Arrays.toString(arr));
	}
}


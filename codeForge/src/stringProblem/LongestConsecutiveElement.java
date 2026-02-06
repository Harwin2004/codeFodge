package stringProblem;

import java.util.Arrays;

public class LongestConsecutiveElement {
	public static void main(String[] args) {
		int arr[] = {1,0,1,2};
		int count = 1;
		int max = Integer.MIN_VALUE;
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		
		for(int i=0 ; i<arr.length-1 ; i++) {
			System.out.println(arr[i+1] +" - " + arr[i] + " => " + (arr[i+1] - arr[i]));
			if(arr[i+1] - arr[i] == 1) {
				count++;
			}else {
				max = max>count?max:count;
			}
		}
		
		System.out.println(max);
	}
}

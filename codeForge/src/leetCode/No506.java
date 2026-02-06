package leetCode;

import java.util.Arrays;

public class No506 {
	public static void main(String[] args) {
	
		int[] score = {10,3,8,9,4};
		String[] result = new String[score.length];
		
		for(int i=0 ; i<score.length ; i++) {
			int count = 0;
			for(int j=0 ; j<score.length ;j++) {
				if(score[i] > score[j]) {
					count++;
				}
			}int rank = score.length - count;
			if(rank == 1) result[i] = "Gold Medal";
			else if(rank == 2) result[i] = "Silver Medal";
			else if(rank == 3) result[i] = "Bronze Medal";
			else result[i] = rank + "";
		}
		
		System.out.println(Arrays.toString(result));
	}
}
//sucessfull
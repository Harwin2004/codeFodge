package leetCode;

import java.util.Arrays;

public class No492 {
	public static void main(String[] args) {
		int area = 10000000;
		int arr[] =new int[2];
		int min = Integer.MAX_VALUE;
		for(int i=1 ; i<=area/2 ; i++) {
			for(int j=i ; j<=area/2 ;j++) {
				if(i*j == area) {
					int sum = i+j;
					if(sum<min) {
						arr = new int[]{j,i};
					}
				}
			}
			System.out.println(Arrays.toString(arr));
		}
		System.out.println(arr[0]);
		System.out.println(Arrays.toString(arr));
		System.out.println();
	}
}
//failed
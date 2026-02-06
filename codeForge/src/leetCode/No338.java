package leetCode;

import java.util.Arrays;

public class No338 {
	public static void main(String[] args) {
		int n  = 5;
		int arr[] = new int[n+1];
        if(n==0) {
        	System.out.println(Arrays.toString(arr));
        	System.exit(1);
        }
		arr[1] = 1;
		
		
		for(int i=2 ; i<=n ; i++) {
			int total =1;
			int j = i;
			 do{
				total += j%2;
				j/=2;
			}while (!(j ==1));
			arr[i] = total;
		}
		
		System.out.println(Arrays.toString(arr));
		
		
		
		
	}
}
//sucessfull
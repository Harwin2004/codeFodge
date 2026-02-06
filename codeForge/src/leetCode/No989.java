package leetCode;

import java.util.ArrayList;

public class No989 {
	public static void main(String[] args) {
		int nums[] = {2,1,5};
		int k = 806;
		int carry = 0;
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for(int i=nums.length-1 ; i>=0 ; i--) {
			int digit = nums[i] + carry + k;
			k=0;
			carry =0;
			
			if(digit >=10) {
				carry = digit / 10;
				digit %= 10;
			}
			list.addFirst(digit);
		}
		
		while(carry != 0) {
			list.addFirst(carry % 10);
			carry /= 10;
			System.out.println(carry);
		}
		
		System.out.println(list);
	}
}

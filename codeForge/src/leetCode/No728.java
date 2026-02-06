package leetCode;

import java.util.ArrayList;

public class No728 {
	public static void main(String[] args) {
		int left = 1;
		int right = 22;
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		for(int i=left ; i<=right ; i++) {
			if(isSeflDividingNumber(i)) list.add(i);
		}
		
		System.out.println(list);
	}
	
	static boolean isSeflDividingNumber(int n) {
		int num = n;
		while(n!=0) {
			int digit = n % 10;
			if(digit == 0 || num % digit != 0 ) return false;
			n/=10;
		}
		return true;
	}
}

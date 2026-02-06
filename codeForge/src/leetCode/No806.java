package leetCode;

import java.util.Arrays;

public class No806 {
	public static void main(String[] args) {
		int widths[] = {10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10};
		String s = "abcdefghijklmnopqrstuvwxyz";
		
		int pixel = 0;
		int row = 1;
		for(char str : s.toCharArray()) {
			int num = widths[str - 'a'];
			if(pixel + num > 100) {
				pixel = 0;
				row++;
			}
			pixel += num;
		}
		
		System.out.println(Arrays.toString(new int[] {row,pixel}));
	}
}
//sucessfull
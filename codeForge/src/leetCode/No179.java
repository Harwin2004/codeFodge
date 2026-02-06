package leetCode;

import java.util.Arrays;

public class No179 {
	public static void main(String[] args) {
		int nums[] = {3,30,35,5,9};
		String str[] = new String[nums.length];
		int index = 0;
        for(int a: nums){
            str[index++] = a + "";
        }

        Arrays.sort(str, (x,y) -> (y+x).compareTo(x+y));
        StringBuilder s = new StringBuilder();

        for(String s1 : str){
            s.append(s1);
        }
        System.out.println(s);
	}
	
}
//sucessfull
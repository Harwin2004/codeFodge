package leetCode;

import java.util.Arrays;

public class No455 {
	public static void main(String[] args) {
		int g[] = {10,9,8,7};
		int s[] = {5,6,7,8};
		
		System.out.println(findContentChildren(g, s));
	}
	
	public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        
        System.out.println(Arrays.toString(g));
        System.out.println(Arrays.toString(s));
        
        int i = 0;
        int j = 0;
        
        while(i<g.length && j<s.length) {
        	if(g[i] <= s[j]) {
        		i++;
        	}
        	j++;
        }
        return i;
    }
}
//sucessfull
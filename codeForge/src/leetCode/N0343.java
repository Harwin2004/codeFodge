package leetCode;

import java.util.Arrays;

public class N0343 {
	public static void main(String[] args) {
		String s = ", , , ,        a, eaefa";
		
		System.out.println(Arrays.asList(s.split(" ")).stream().filter((str) -> !str.isEmpty()).count());
	}
}
//sucessfull
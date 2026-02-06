package leetCode;

import java.util.ArrayDeque;

public class No1047 {
	public static void main(String[] args) {
		String s = "abbaca";
		
		ArrayDeque<Character> stack = new ArrayDeque<Character>();
		
		for(char ch : s.toCharArray()) {
			if(!stack.isEmpty() && stack.peek() == ch) stack.pop();
			else stack.push(ch);
		}
		
		StringBuilder str = new StringBuilder();
		
		while(!stack.isEmpty()) {
			str.append(stack.pollLast());
		}
		
		System.out.println(str.toString());
		
	}
}
//sucessfull
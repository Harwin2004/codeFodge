package stringProblem;

import java.util.Stack;

public class ValidParenthessis {
	public static void main(String[] args) {
		String s = "()}";
		String check = "(){}[]<>";
		boolean flag = false;
		String top = "";
		int open = 0;
		int close = 0;
		
		Stack<String> stack = new Stack<String>();
		
		if(s.startsWith(")") || s.startsWith("}") || s.startsWith("]") || s.startsWith(">"))  {
			System.out.println(false);
			System.exit(1);
		}
		
		for(int i=0 ; i<s.length() ; i++) {
			String ch = s.charAt(i) + "";
			if ("({[<".contains(ch)) {
				open++;
			}else if(")}]>".contains(ch)) {
				close++;
			}
		}
		
		for(int i=0 ; i<s.length() ; i++) {
			String ch = s.charAt(i) + "";
			
			if ("({[<".contains(ch)) {
				//System.out.println(ch);
				stack.push(ch);
                flag = true;
			}else if(")}]>".contains(ch) && !stack.isEmpty()) {
                if(top.equals(ch)){
                    System.out.println(stack.pop());
                }else{
                    System.out.println(false);
                }
						
            }
			ch = stack.isEmpty()?"": stack.peek();
			top = check.charAt(check.indexOf(ch)+1)+"";
		}
		
		System.out.println(stack);
		
		System.out.println(stack.isEmpty() && flag && open == close);
	}
}

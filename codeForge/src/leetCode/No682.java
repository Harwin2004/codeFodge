package leetCode;

import java.util.ArrayList;

public class No682 {
	public static void main(String[] args) {
		String operation[] = {"5","2","C","D","+"};
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for(String ch : operation) {
			changes(ch, list);
		}
		
		System.out.println(list);
		int sum = 0;
		for(int a : list) {
			sum+=a;
		}
		System.out.println(sum);
	}
	
	static void changes(String str, ArrayList<Integer> list) {
		switch(str) {
			case "+":
				int a = list.get(list.size()-1);
				int b = list.get(list.size()-2);
				list.add(a + b);
				break;
			case "D":
				int c = list.get(list.size()-1);
				list.add(2 * c);
				break;
			case "C":
				list.removeLast();
				break;
			default:
				int d = Integer.parseInt(str);
				list.add(d);
		}
	}
}
//sucessfull
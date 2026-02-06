package leetCode;

import java.util.ArrayList;

public class No500 {
	public static void main(String[] args) {
		String words[] = {"Hello","Alaska","Dad","Peace"};
		
		String line1 = "qwertyuiopQWERTYUIOP";
		String line2 = "asdfghjklASDFGHJKL";
		String line3 = "zxcvbnmZXCVBNM";
		ArrayList<String> list = new ArrayList<String>();
		
		for(String str: words) {
			String line;
			if(line1.contains(str.charAt(0)+"")) line = line1;
			else if (line2.contains(str.charAt(0)+"")) line =line2;
			else line =line3;
			
			boolean flag = true;
			for(char ch : str.toCharArray()) {
				if(!line.contains(ch +"")) {
					flag = false;
				}
			}
			if(flag) list.add(str);
			
			
		}
		
		System.out.println(list.toArray(String[] :: new));
	}
}
//sucessfull
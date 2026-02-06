package leetCode;

public class No696 {
	public static void main(String[] args) {
		String s = "00110011";
		
		int count = 0;
		int i=0;
		int j=0;
		int max = Integer.MIN_VALUE;
		
		while(j<s.length()) {
			//System.out.println(j);
			if(s.charAt(j) == '1') {
				count++;
			}
			if(count > 2) {
				System.out.println(j);
				
				String sub = s.substring(i, j);
				if(max < sub.length()) max = sub.length();
				
				boolean flag = true;
				while(flag) {
					if(s.charAt(i) == '1') {
						count--;
						if(count == 1) flag = false;
					}
					i++;
				}
			}
			j++;
		}
		if(max == 0) max = s.length();
		System.out.println("count -> " + count);
		System.out.println(i + ", " + j);
		System.out.println("max -> " + max);
	}
}
//sucessfulll but wrong question
//the question i thought was -> greatest substring where is contains two of 1
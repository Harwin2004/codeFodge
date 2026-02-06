package leetCode;

public class No551 {
	public static void main(String[] args) {
		String s = "PPALLL";
		int record = 0;
		
		for(char ch : s.toCharArray()) {
			if(ch == 'A') record +=1;
		}
		if(record >= 2) {
			System.out.println(false);
		}else if(s.contains("LLL")) {
			System.out.println(false);
		}else {
			System.out.println(true);
		}
	}
}
//sucessfull
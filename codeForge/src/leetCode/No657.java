package leetCode;

public class No657 {
	public static void main(String[] args) {
		String moves = "LL";
		
		int x = 0;
        int y = 0;
		
		for(char ch : moves.toCharArray()) {
			if(ch == 'U') y += 1;
			else if(ch == 'D') y += -1;
			else if(ch == 'R') x += 1;
			else if(ch == 'L') x += -1;
		}
		
		if(x == 0 && y == 0) System.out.println(true);
		else System.out.println(false);
	}
}
//sucessfull
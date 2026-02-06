package leetCode;

public class No367 {
	public static void main(String[] args) {
		int num = 625;
		
		
		double square = Math.sqrt(num);
		int value = (int) square;
		
		if(square == value) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
	}
}
//sucessfull
package stringProblem;

public class Sample {
	public static void main(String[] args) {
		int odd=0;
		for (int i = 1; i <= 10; i++) {
			int res=i+1;
			
			if(res%2==0)
				System.out.println("1 + "+i+" = "+res);
			else
			{
				odd+=res;
				int res1=odd+1;
				System.out.println("1 + "+odd+" = "+res1);
			}
		}
	}
}

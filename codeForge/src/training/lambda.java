package training;

interface bad{
	int add(int a, int b);
}


public class lambda{
	public static void main(String[] args) {
		bad t = (a,b) -> a+b;
		
		System.out.println(t.add(5, 5));
	}
}

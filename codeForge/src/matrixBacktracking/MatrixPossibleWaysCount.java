package matrixBacktracking;

public class MatrixPossibleWaysCount {
	public static void main(String[] args) {
		int target[] = {3,3};
		int count[] = {0};
		
		parse(target[0], target[1], count);
		System.out.println(count[0]);
	}
	
	static void parse(int x,int y, int count[]) {
		
		if(x!= 0) parse(x-1, y, count);

		
		if(y!=0) parse(x, y-1, count);
		
		
		if(x==0 && y==0) count[0]++;
	}
}

package leetCode;

public class No766 {
	public static void main(String[] args) {
		int matrix[][] = {{1,2,3,4},{5,1,2,3},{9,5,1,2}};
		
		int i=0;
		while(i<matrix[0].length - 1) {
			if(!check(0, i++, matrix)) System.out.println(false);
		}
		
		int j=1;
		while(j<matrix.length - 1) {
			System.out.println(j);
			if(!check(j++, 0, matrix)) System.out.println(false);
		}
	}
	
	static boolean check(int i, int j, int[][] matrix) {
		int value = matrix[i][j];
		System.out.println("("+i+", "+j+")");
		System.out.println("x limit -> " + matrix[0].length);
		System.out.println("y limit -> " + matrix.length);
		while(i< matrix.length && j< matrix[0].length) {
			if(value != matrix[i++][j++]) return false;
		}
		return true;
	}
}
//sucessfull
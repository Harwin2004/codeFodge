package leetCode;

public class No867 {
	public static void main(String[] args) {
		int matrix[][] = {{1,2,3},{4,5,6}};
		
		int row = matrix.length;
		int column = matrix[0].length;
		int tranpose[][] = new int[column][row];
		
		for(int i=0 ; i<row ; i++) {
			for(int j=0 ; j<column ; j++) {
				tranpose[j][i] = matrix[i][j];
			}
		}
	}
}
//sucessfull
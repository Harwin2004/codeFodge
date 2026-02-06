package matrixBacktracking;

public class N_Queens {
	public static void main(String[] args) {
		int n = 8;
		
		String[][] matrix = new String[n][n];
		parse(matrix, n, 0);
		
		System.out.println(count);
		System.out.println(".".equals(null));
		
	}
	
	static int count;
	
	static void parse(String[][] matrix, int queenRemain, int n) {
		if(queenRemain == 0) {
			count++;
			return;
		}
		if(n==matrix.length)return;
		
		
		for(int i=0 ; i<matrix[n].length ; i++) {
			if(!".".equals(matrix[n][i])) {
				String[][] clone = copy(matrix);
				placeQueen(clone, n, i);
				parse(clone, queenRemain-1, n+1);
			}
		}

	}
	
	static void placeQueen(String[][] matrix, int x, int y) {
	    int n = matrix.length;

	    for (int i = 0; i < n; i++) {
	        // Rook moves
	        matrix[x][i] = "."; // same row
	        if(i >= x) {
	        	matrix[i][y] = "."; // same column

		        // Bishop moves ↘
		        int d1 = y - x + i; 
		        if (d1 >= 0 && d1 < n) {
		            matrix[i][d1] = ".";
		        }
		        
		        // Bishop moves ↙
		        int d2 = y + x - i; 
		        if (d2 >= 0 && d2 < n) {
		            matrix[i][d2] = ".";
		        }
	        }
	    }
	    // Place the queen last
	    matrix[x][y] = "Q";
	}
	
	static String[][] copy(String[][] matrix){
		String[][] res = new String[matrix.length][];
		
		for(int i=0 ; i<matrix.length ; i++) {
			res[i] = matrix[i].clone();
		}
		return res;
	}
	
	static void printMatrix(String[][] matrix) {
		for(int i=0 ; i<matrix.length ; i++) {
			for(int j=0 ; j<matrix[i].length ; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
	}
}

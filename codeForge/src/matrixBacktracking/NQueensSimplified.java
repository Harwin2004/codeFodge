package matrixBacktracking;

public class NQueensSimplified {
	public static void main(String[] args) {
		int n=4;
		
		boolean[][] board = new boolean[n][n];
		parse(board, 0);
		System.out.println(count);
		
	}
	static int count;
	static void parse(boolean[][] board, int row) {
		if(row == board.length) {
			count++;
			return;
		}
		
		for(int col=0 ; col < board.length ; col++) {
			if(isSafe(board, row, col)) {
				board[row][col] = true;
				parse(board, row+1);
				board[row][col] = false;
			}
		}
	}
	
	static boolean isSafe(boolean[][] board, int row, int col) {
		for (int i = 1; i <= row; i++) {
	        // Check column
	        if (board[row - i][col] == true) return false;

	        // Check upper-left diagonal
	        if (col - i >= 0 && board[row - i][col - i] == true) return false;

	        // Check upper-right diagonal
	        if (col + i < board.length && board[row - i][col + i] == true) return false;
	        
	    }
		return true;
	}
}

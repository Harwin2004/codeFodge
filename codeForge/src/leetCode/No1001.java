package leetCode;

import java.util.Arrays;

public class No1001 {
	public static void main(String[] args) {
		int n = 5;
		int[][] lamps = {
				{0,0},
				{1,0}
		};
		int[][] queries = {
				{1,1},
				{1,1}
		};
		int[] ans = new int[queries.length];
		
		
		boolean[][] board = new boolean[n][n];
		
		//lighting all lamp
		for(int[] lamp:lamps) {
			int x = lamp[0];
			int y = lamp[1];
			
			board[x][y] = true;
		}
		
		int i = 0;
		for(int[] query : queries) {
			int x = query[0];
			int y = query[1];
			
			if(isSafe(board, x, y)) ans[i] = 0;
			else ans[i] = 1;
			
			if(i < lamps.length) {
				x = lamps[i][0];
				y = lamps[i][1];
				
				board[x][y] = false;
			}
			i++;
		}
		
		System.out.println(Arrays.toString(ans));
	}
	static boolean isSafe(boolean[][] board, int row, int col) {
	    int n = board.length;

	    // All 8 queen directions
	    int[][] directions = {
	        {-1, 0}, {1, 0},   // up, down
	        {0, -1}, {0, 1},   // left, right
	        {-1, -1}, {1, 1},  // ↖, ↘
	        {-1, 1}, {1, -1}   // ↗, ↙
	    };

	    for (int[] dir : directions) {
	        int r = row + dir[0];
	        int c = col + dir[1];

	        while (r >= 0 && r < n && c >= 0 && c < n) {
	            if (board[r][c]) return false;
	            r += dir[0];
	            c += dir[1];
	        }
	    }

	    return true;
	}




}

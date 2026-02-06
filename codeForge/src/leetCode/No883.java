package leetCode;

import java.util.Arrays;

public class No883 {
	public static void main(String[] args) {
		int grid[][] = {{1,0},{0,2}};
		
		int length = grid.length;
		int maxElement = 0;
		int maxRow[] = new int[length];
		int maxColumn[] = new int[length];
		
		for(int i=0; i<length ; i++) {
			for(int j=0 ; j<length ; j++) {
				if(grid[i][j] != 0) maxElement++;
				maxRow[i] = Math.max(maxRow[i], grid[i][j]);
				maxColumn[j] = Math.max(maxColumn[j], grid[i][j]);
				
			}
		}
		
		int sumRows = 0;
		int sumColumn = 0;
		for(int i=0 ; i<length ; i++) {
			sumRows += maxRow[i];
			sumColumn += maxColumn[i];
		}		
		
		int result = maxElement + sumColumn + sumRows;
		System.out.println(result);
		
		System.out.println("max element -> " + maxElement);
		System.out.println("max in each row -> " + Arrays.toString(maxRow));
		System.out.println("max in each column -> " + Arrays.toString(maxColumn));
	}
}
//sucessfull
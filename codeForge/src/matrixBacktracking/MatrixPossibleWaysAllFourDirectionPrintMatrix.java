package matrixBacktracking;

import java.util.ArrayList;
import java.util.List;

public class MatrixPossibleWaysAllFourDirectionPrintMatrix {
	public static void main(String[] args) {
		int x = 3;
		int y = 3;
		boolean[][] travesed = new boolean[x][y];
		int[][] resultPath = new int[x][y];
		
		parse(0, 0, travesed, "", resultPath, 1);
		System.out.println(list);
		System.out.println(count);
	}
	
	static List<String> list = new ArrayList<>();
	static int count;
	
	static void parse(int x, int y, boolean[][] travesed, String path, int[][] resultPath, int step) {
		if(travesed[x][y]) return;
		
		travesed[x][y] = true;
		resultPath[x][y] = step;
		
		//if end is reached
		if(x == travesed.length - 1 && y == travesed[0].length - 1) {
			list.add(path);
			count++;
			travesed[x][y] = false;
			step = 0;
			System.out.println(path);
			printMatrix(resultPath);
			return;
		}
		
		//parsing down
		if(x != travesed.length - 1)parse(x + 1, y, travesed, path + "D", resultPath, step + 1);
		
		//parsing up
		if(x != 0) parse(x -1, y, travesed, path + "U", resultPath, step + 1);
		
		//parsing right
		if(y != travesed[0].length - 1)parse(x, y + 1, travesed, path + "R", resultPath, step + 1);
		
		//parsing left
		if(y != 0) parse(x, y - 1, travesed, path + "L", resultPath, step + 1);
		
		travesed[x][y] = false;
		resultPath[x][y] = 0;
	}
	
	static void printMatrix(int[][] matrix) {
		for(int i=0 ; i<matrix.length ; i++) {
			for(int j=0 ; j<matrix[0].length ; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();
	}
}

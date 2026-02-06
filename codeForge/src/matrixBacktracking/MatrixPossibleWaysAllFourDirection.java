package matrixBacktracking;

import java.util.ArrayList;
import java.util.List;

public class MatrixPossibleWaysAllFourDirection {
	public static void main(String[] args) {
		boolean[][] travesed = new boolean[3][3];
		
		parse(0, 0, travesed, "");
		System.out.println(list);
		System.out.println(count);
	}
	
	static List<String> list = new ArrayList<>();
	static int count;
	
	static void parse(int x, int y, boolean[][] travesed, String path) {
		if(travesed[x][y]) return;
		
		travesed[x][y] = true;
		if(x == travesed.length - 1 && y == travesed[0].length - 1) {
			list.add(path);
			count++;
			travesed[x][y] = false;
			return;
		}
		
		if(x != travesed.length - 1)parse(x + 1, y, travesed, path + "D");
		
		if(x != 0) parse(x -1, y, travesed, path + "U");
		
		if(y != travesed[0].length - 1)parse(x, y + 1, travesed, path + "R");
		
		if(y != 0) parse(x, y - 1, travesed, path + "L");
		
		travesed[x][y] = false;
	}
	
	static boolean[][] copy(boolean[][] matrix){
		boolean[][] res = new boolean[matrix.length][];
		
		for (int i = 0; i < matrix.length; i++) {
		    res[i] = matrix[i].clone(); // single native copy for each row
		}
		return res;
	}
}

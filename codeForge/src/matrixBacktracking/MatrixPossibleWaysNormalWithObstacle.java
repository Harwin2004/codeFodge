package matrixBacktracking;

import java.util.ArrayList;
import java.util.List;

public class MatrixPossibleWaysNormalWithObstacle {
	public static void main(String[] args) {
		
		boolean[][] obstacle = {
			    {false, false, true,  false, false}, // Row 0
			    {false, true,  false, false, false}, // Row 1
			    {false, false, false, false, false}  // Row 2
			};
		parse(0, 0,"" , obstacle);
		
		System.out.println(count);
		System.out.println(list);
	}
	
	static int count = 0;
	static List<String> list = new ArrayList<String>();
	
	static void parse(int x, int y, String str, boolean[][] obstacle) {
		
		if(obstacle[x][y] == true) return;
		
		if(x == obstacle.length -1 && y == obstacle[0].length - 1) {
			count++;
			list.add(str);
		}
		
		if(x!=obstacle.length -1) parse(x+1, y,str + "D", obstacle);
		
		if(y!=obstacle[0].length -1) parse(x, y+1,str + "R", obstacle);
	}
}

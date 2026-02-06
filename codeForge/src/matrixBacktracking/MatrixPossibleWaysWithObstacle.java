package matrixBacktracking;

import java.util.ArrayList;
import java.util.List;

public class MatrixPossibleWaysWithObstacle {
	public static void main(String[] args) {
		int target[] = {2,2};
		int obstacle[] = {1,1};
		
		parse(target[0], target[1], "", obstacle);
		
		System.out.println(count);
		System.out.println(list);
	}
	
	static int count = 0;
	static List<String> list = new ArrayList<String>();
	
	static void parse(int x, int y,String str, int[] obstacle) {
		if(x == obstacle[0] && y == obstacle[1]) return;
		if(x == 0 && y ==0) {
			count++;
			list.add(str);
		}
		
		if(x!=0) parse(x-1, y,str + "R", obstacle);
		
		if(y!=0) parse(x, y-1,str + "D", obstacle);
	}
}

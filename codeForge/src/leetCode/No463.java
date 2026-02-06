package leetCode;

public class No463 {
	public static void main(String[] args) {
		int grid[][] = {
			{0,1,0,0},
			{1,1,1,0},
			{0,1,0,0},
	        {1,1,0,0}
		};
		
		System.out.println(grid[2].length);
		int perimeter = 0;
		for(int i=0 ; i<grid.length ; i++) {
			System.out.println("Row " + i);
			for(int j=0 ; j<grid[i].length ; j++) {
				if(grid[i][j] == 1) {
					int left = (j == 0 || grid[i][j-1] == 0) ? 1 : 0;
					int up = (i == 0 || grid[i-1][j] == 0) ? 1 : 0;
					int right = (j == grid[i].length-1 || grid[i][j+1] == 0) ? 1 : 0;
					int down = ( i == grid.length-1 || grid[i+1][j] == 0) ? 1 : 0;
					
					perimeter += up + right + down + left;
					System.out.println("left -> " + left);
					System.out.println("up -> " + up);
					System.out.println("right -> " + right);
					System.out.println("down -> " + down);
				}
				System.out.println("(" + i + ", " + j + ")" + " perimeter -> " + perimeter);
				System.out.println();
			}
		}
		
		System.out.println(perimeter);
	}
	
}
//sucessfull
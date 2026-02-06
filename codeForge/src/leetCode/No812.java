package leetCode;

public class No812 {
	public static void main(String[] args) {
		int points[][] = {{0,0},{0,1},{1,0},{0,2},{2,0}};
		
		int xMax = Integer.MIN_VALUE;
		int yMax = Integer.MIN_VALUE;
		
		for(int i=0 ; i<points.length ; i++) {
			for(int j=0 ; j<2 ; j++) {
				if(xMax < points[i][0]) xMax = points[i][0];
				if(yMax < points[i][1]) yMax = points[i][1];
			}
		}
		
		System.out.println(0.5 * xMax * yMax);
	}
}
//only wroks when the triangle lie in x and y axis
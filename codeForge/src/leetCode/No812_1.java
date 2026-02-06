package leetCode;

public class No812_1 {
	public static void main(String[] args) {
		int points[][] = {
				{6,3},{5,2},{5,8},{0,6}
		};
		int i = 0;
		int j = 1;
		int  k =2;
		double max = 0;
		do {
			System.out.println("i -> " + i);
			System.out.println("j -> " + j);
			System.out.println("k -> " + k);

			int part1 = points[i][0] * (points[j][1] - points[k][1]);
			int part2 = points[j][0] * (points[k][1] - points[i][1]);
			int part3 = points[k][0] * (points[i][1] - points[j][1]);
			
			double area = (part1 + part2 + part3) / 2.0;
			area = Math.abs(area);
			if(max < area) max = area;
			System.out.println(area);
			System.out.println();
			
			if (k < points.length - 1) {
			    k++;
			} else if (j < points.length - 2) {
			    j++;
			    k = j + 1; 
			} else if (i < points.length - 3) {
			    i++;
			    j = i + 1; 
			    k = j + 1; 
			} else {
			    break; 
			}
			
			
		}while(true);
		
		System.out.println(max);
	}
}
//sucessfull
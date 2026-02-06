package leetCode;

import java.util.Arrays;

public class No566 {
	public static void main(String[] args) {
		int matrix[][] = {{1,2},{3,4}};
		int r = 2;
		int c = 4;
		
		int result[][] = matrixReshape(matrix, r, c);
		for (int i = 0; i < r; i++) {
		    System.out.println(Arrays.toString(result[i]));
		}
	}
	
	static int[][] matrixReshape(int[][] mat, int r, int c) {
        int matrix[][] = new int[r][c];
        int a = 0;
        int b = 0;
        
        if(mat[1].length * mat.length != r*c) return mat;
        
        for(int i=0 ; i<mat.length ; i++) {
        	for(int j=0 ; j<mat[i].length ; j++) {
        		System.out.println("i -> " + a);
        		System.out.println("j -> " + b);
        		System.out.println(mat[i][j]);
        		System.out.println(matrix[a][b]);
        	
        		matrix[a][b] = mat[i][j];
        		b++;
        		if(b > c) {
        			a++;
        			b=0;
        		}
        	}
        }
        return matrix;
    }
}
//sucessfull
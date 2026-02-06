package leetCode;

import java.util.ArrayList;
import java.util.List;

public class No119 {
	public static void main(String[] args) {
		int n = 3;
		List<Integer> list = generate(n);
		
		System.out.println(list);
	}
	
	public static List<Integer> generate(int numRows) {
        int n = numRows+1;
        int column = 1;
		int count = 2;
		
		List<List<Integer>> matrix = new ArrayList<>();
		
		//initialization
		for(int i=0 ; i<n;i++) {
			List<Integer> row = new ArrayList<Integer>();
			row.add(1);
			if(i != 0) {
				row.add(1);
			}
			matrix.add(row);
		}
		
		for(int i = 2 ; i<n ; i++) {
			List<Integer> row = matrix.get(i-1);
			for(int j=1 ; j<count ; j++) {
				//System.out.println(row + " => " + j);
				int element = row.get(j-1) + row.get(j);
				matrix.get(i).add(j, element);
			}
			count++;
		}
		
        List<List<Integer>> list = matrix;
        return list.get(list.size()-1);
    }
}
//sucessfull
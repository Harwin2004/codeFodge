package leetCode;

import java.util.ArrayList;
import java.util.List;

public class No51 {
	public static void main(String[] args) {
		int n = 4;
		StringBuilder str = new StringBuilder();
		List<List<String>> result = new ArrayList<List<String>>();
		List<StringBuilder> list = new ArrayList<>();
		for(int i=0 ; i<n ; i++) {
			str.append(".");
		}
		for(int i=0 ; i<n ; i++) {
			list.add(new StringBuilder(str));
		}
		parse(list, 0, result);
		System.out.println(result);
	}
	
	
	static void parse(List<StringBuilder> list, int row, List<List<String>> result) {
		
		if(row == list.size()) {
			List<String> res = new ArrayList<String>();
			for(StringBuilder s : list) {
				res.add(s.toString());
			}
			result.add(res);
			
			return;
		}
		
		for(int col=0 ; col< list.size() ; col++) {
			if(isSafe(list,row,col)) {
				list.get(row).setCharAt(col, 'Q');
				parse(list, row+1, result);
				list.get(row).setCharAt(col, '.');
			}
		}
	}
	static boolean isSafe(List<StringBuilder> list, int row, int col) {
	    for (int i = 1; i <= row; i++) {
	        // Check column
	        if (list.get(row - i).charAt(col) == 'Q') return false;

	        // Check upper-left diagonal
	        if (col - i >= 0 && list.get(row - i).charAt(col - i) == 'Q') return false;

	        // Check upper-right diagonal
	        if (col + i < list.size() && list.get(row - i).charAt(col + i) == 'Q') return false;
	    }
	    return true;
	}
	
}

//failed 
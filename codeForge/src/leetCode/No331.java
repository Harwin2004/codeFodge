package leetCode;

import java.util.LinkedHashMap;

public class No331 {
	public static void main(String[] args) {
		String preorder = "1,#";
		
		LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
		String arr[] = preorder.split(",");
		int index[] = {0};
		System.out.println(parsing(arr, index));
	}
	
	static boolean parsing (String arr[], int index[]) {
		
		index[0]++;
		if(index[0] == arr.length) return true;
		
		boolean b1 = false;
		boolean b2 = false;
		
//		System.out.println(arr[index[0]]);
		if(arr[index[0]] != "#") b1 = parsing(arr, index);
		
		if(arr[index[0]] != "#") b2 = parsing(arr, index);
		
		if(b1 && b2) return true;
		else return false;
		
		
	}
}
//failed
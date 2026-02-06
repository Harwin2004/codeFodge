package leetCode;


public class No168 {
	public static void main(String[] args) {
		int columnNumber = 701; // ZY
		//int columnNumber = 28; // AB
		String[] map = {
				"A", "B", "C", "D", "E", "F", "G", "H", "I", 
		        "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", 
		        "T", "U", "V", "W", "X", "Y", "Z", 
		    };
		String data = "";
		//System.out.println(map.length);
		
		while(columnNumber != 0){
			columnNumber--;
			int digit = columnNumber%26;
			data = map[digit] + data;
			columnNumber = columnNumber/26;
			System.out.println(columnNumber + ", " + digit + " => " + data);
		}
		
		System.out.println(data);
	}
}

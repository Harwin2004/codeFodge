package leetCode;

public class No2129 {
	public static void main(String[] args) {
		String title = "capiTalIze tHe titLe";
		
		String data[] = title.toLowerCase().split(" ");
		String result = "";
		
		for(int i=0 ; i<data.length ; i++) {
			StringBuilder str = new StringBuilder(data[i]);
			
			if(str.length() <= 2) str.toString().toLowerCase();
			else str.setCharAt(0, data[i].toUpperCase().charAt(0));
			
			result += str + " ";
		}
		
		System.out.println(result.trim());
	}
}
//sucessfull
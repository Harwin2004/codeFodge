package stringProblem;

public class RomanToInteger {
	public static void main(String[] args) {
		String roman = "IVXLCDM";
		int[] value = {1,5,10,50,100,500,1000};
		
		String data = "MMCMXCIV";
		int sum = 0;
		
		while(data != "" && data != data.substring(data.length()-1)) {
			int current = value[roman.indexOf(data.charAt(0))];
			int next = value[roman.indexOf(data.charAt(1))];
			
			if(current >= next) {
				sum += current; 
				data = data.substring(1);
			}else{
				sum += next-current;
				data = data.substring(2);
			}
		}
		
		if(data == "") {
			System.out.println(sum);
		}else if(data == data.substring(data.length()-1)) {
			sum += value[roman.indexOf(data.charAt(0))];
			System.out.println(sum);
		}
	}
		
}
//for(int i=0 ; i<data.length() ; i++) {
//	sum += value[data.indexOf(data.charAt(i))];
//}
//
//System.out.println(sum);
	
//	for(int i=0 ; i<data.length() ; i++) {
//		
//		int current = value[data.indexOf(data.charAt(i))];
//		int next = (i == data.length()-1) 1?0;
//		
//		if(current < next) {
//			sum = next - current;
//			i++;
//		}else {
//			sum += value[data.indexOf(data.charAt(i))];
//		}
//	}
//	
//	System.out.println(sum);
//}
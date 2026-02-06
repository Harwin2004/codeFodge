package training;

public class ConsecutiveArray {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		boolean decision = consective(arr);
		
		
		if(decision) {
			System.out.println("Consective number");
		}else {
			System.out.println("Not consective number");
		}
	}
	
	public static boolean consective(int[] arr) {
		for(int i=0;i<arr.length-1 ; i++) {
			if(arr[i+1] - arr[i] != 1) {
				return false;
			}
		}
		return true;
	}
}

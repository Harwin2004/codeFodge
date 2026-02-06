package training;

public class Not {
	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5,6,5,4,3,2,1};
		
		int sum = 0;
		for(int a : arr) {
			sum = sum ^ a;
		}
		System.out.println(sum);
	}
}

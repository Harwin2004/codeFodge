package leetCode;

public class No3477 {
	public static void main(String[] args) {
		int[] fruits = {4,2,5};
		int[] baskets = {3,5,4};
		
		int count = 0;
		for(int a : fruits) {
			for(int i=0 ; i<baskets.length ; i++) {
				if(a <= baskets[i] && baskets[i] != Integer.MAX_VALUE) {
					count++;
					baskets[i] = Integer.MAX_VALUE;
					break;
				}
			}
		}
		
		System.out.println(fruits.length - count);
	}
}

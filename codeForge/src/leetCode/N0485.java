package leetCode;

public class N0485 {
	public static void main(String[] args) {
		int nums[] = {1,0,1,1,0,1};
		int count = 0;
		int max = 0;
		for(int a: nums) {
			if(a == 1)count++;
			if(a == 0){
				max = Math.max(max, count);
				count = 0;
			}
			System.out.println("Count => " + count);
			System.out.println("max => " + max);
			System.out.println();
		}
		if(count >max) max = count;
		System.out.println(max);
		
	}
}
//sucessfull
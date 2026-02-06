package leetCode;

public class No724 {
	public static void main(String[] args) {
		int nums[] = {1,7,3,6,5,6};
		
		System.out.println(sum(0, nums.length, nums));
		
		for(int i=0 ; i<nums.length ; i++) {
			int sum1 = sum(0, i, nums);
			int sum2 = sum(i+1, nums.length, nums);
			System.out.println(sum1 + " == " + sum2);
			if(sum1 == sum2) {
				System.out.println(i);
				System.exit(1);
			}
		}
		System.out.println(-1);
	}
	
	static int sum(int start, int end, int[] nums) {
		int sum = 0;
		for(int i=start ; i<end ; i++) {
			sum+=nums[i];
		}
		return sum;
	}
}
//sucessfull
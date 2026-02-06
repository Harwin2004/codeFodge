package leetCode;

public class No628 {
	public static void main(String[] args) {
		int nums[] = {-100,-98,-1,2,3,4};
		
		int positiveMultiplier = 1;
		int positiveCount = 0;
		int negativeMultiplier = 1;
		int negativeCount = 0;
		
		
		for(int a: nums) {
			if(a < 0) {
				negativeMultiplier *= (-1 * a);
				negativeCount++;
			}
			else if(a > 0) {
				positiveCount *= a;
				positiveCount++;
			}
		}
		System.out.println("Positive Multiplier: " + positiveMultiplier);
        System.out.println("Positive Count: " + positiveCount);
        System.out.println("Negative Multiplier: " + negativeMultiplier);
        System.out.println("Negative Count: " + negativeCount);
        
        int max = 0;
        
        if(negativeMultiplier > positiveMultiplier && negativeCount > 2) {
        	System.out.println("hi");
        	max =  nums[0] * nums[1] * nums[nums.length-1];
        }else {
        	max = nums[nums.length-3] * nums[nums.length-2] * nums[nums.length-1];
        }
        
        System.out.println(max);
	}
}
//failed
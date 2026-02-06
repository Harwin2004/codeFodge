package leetCode;

public class No747 {
	public static void main(String[] args) {
		int nums[] = {3,6,1,0};
		
		int max = Integer.MIN_VALUE;
		int maxIndex = -1;
		int secondMax = Integer.MIN_VALUE;
		for (int i =0 ; i<nums.length ; i++) {
            if (nums[i] > max) {
                secondMax = max;
                max = nums[i];
                maxIndex = i;
            } else if (nums[i] > secondMax && nums[i] != max) {
                secondMax = nums[i];
            }
        }
		if(secondMax*2 > max) {
			System.out.println(-1);
		}else {
			System.out.println(maxIndex);
		}
		

	}
}
//sucessfull
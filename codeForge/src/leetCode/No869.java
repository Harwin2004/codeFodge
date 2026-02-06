package leetCode;

public class No869 {
	public static void main(String[] args) {
		int nums[] = {};
		
		boolean flag;
		int i = 0;
		int j = 1;
		
		while(j<nums.length) {
			if(nums[j] > nums[i]) {
				flag = true;
				break;
			}else if(nums[j] < nums[i]) {
				flag = false;
				break;
			}else {
				i++;j++;
			}
		}
	}
}
//failed
package leetCode;

public class No674 {
	public static void main(String[] args) {
		int nums[] = {1,3,5,4,7};
		
		int i=0;
		int j=0;
		int max = -1;
		
		
		while(j<nums.length) {
			if(nums[j] < nums[j+1 >= nums.length ? j : j+1]) {
				j++;
			}else {
				j++;
				System.out.println(j + ", " + i);
				if(max < j-i) {
					max = j-i;
				}
				i=j;
			}
		}
		System.out.println(max);
		
	}
}
//sucessfull
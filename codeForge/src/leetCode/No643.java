package leetCode;

public class No643 {
	public static void main(String[] args) {
		int nums[] = {-1};
		int k = 1;
		
		double max = Integer.MIN_VALUE;
		int i=0;
		int j= k-1;
		
		while(j<nums.length) {
			int x = i;
			int sum = 0;
			while(x <= j) {
				sum += nums[x++];
			}
			double avg = sum/(double)k;
			System.out.println(avg);
			if(max < avg) max = avg;
			i++;
			j++;
		}
		
		System.out.println(max);
	}
}
//sucessfull
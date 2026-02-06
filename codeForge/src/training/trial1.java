package training;

public class trial1 {
	public static void main(String[] args) {
		int nums[] = {2,1,5,1,3,2};
		int  k = 3;
		
		int i = 0;
		int j = k-1;
		int max = 0;
		while(j<nums.length) {
			int sum  = 0;
			int count =i;
			while(count<= j) sum+=nums[count++];
			max = Math.max(max, sum);
			i++;
			j++;
		}
		System.out.println(max);
	}
}

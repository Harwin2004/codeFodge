package leetCode;

public class No84 {
	public static void main(String[] args) {
		int arr[] = {2,4};
		int max = 0;
		int current = 0;
		while(current < arr.length) {
			int i = current - 1;
			int j = current + 1;
			
			boolean flag1 = true;
			boolean flag2 = true;
			
			int count = 1;
			while(flag1 || flag2) {
				
				if(i >= 0 && flag1) {
					
					if(arr[i] >= arr[current])  count++;
					else flag1= false;
					i--;
					
				}else flag1 = false;
				
				if(j < arr.length && flag2) {
					
					if(arr[j] >= arr[current]) count++;
					else flag2 = false;
					j++;
				}else flag2 = false;
				
				
			}
			int area = arr[current] * count;
			max = Math.max(max, area);
			current++;
		}
		
		System.out.println(max);
		
	}
}
// correct logic and code but gives time limit exceed
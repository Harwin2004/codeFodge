	package training;
	
	import java.util.Arrays;
	
	public class FindingElementSorted2DArray {
		public static void main(String[] args) {
			int[][] arr = {
				    {  2,   5,   8,  12,  15,  19,  22,  27,  31,  36 }
				};
			int target = 28;
			
			int start = 0;
			int end = arr.length - 1;
			
			while(start <= end) {
				int mid = start + (end - start) / 2;
				
				if(arr[mid][0] < target) {
					start = mid + 1;
				}else if(arr[mid][0] > target) {
					end = mid - 1;
				}else {
					break;
				}
			}
			if(end == -1) {
				System.out.println("element not found");
				return;
			}
			int row[] = arr[end];
			
			System.out.println(Arrays.toString(row));
			
			start = 0;
			end = row.length - 1;
			
			while(start <= end) {
				int mid = start + (end - start) / 2;
				
				if(row[mid] < target) {
					start = mid + 1;
				}else if(row[mid] > target) {
					end = mid - 1;
				}else {
					System.out.println(mid);
					return;
				}
			}
			
			System.out.println("target not found");
		}
	}

package leetCode;

public class No33 {
	public static void main(String[] args) {
		int nums[] = {200, 210, 220, 230, 240, 250, 260, 270, 280, 290, 300, 10, 20, 30, 40, 50, 60, 70, 80, 90};
		int target = 10;
		System.out.println(nums[findPrivot(nums)]);
		
		int privot = findPrivot(nums);
		int index = -1;
		if(privot == -1) {
			index = binarySearch(nums, target, 0, nums.length - 1);
		}
		if(nums[0] <= target && target <= nums[privot]) {
			System.out.println("here");
			index = binarySearch(nums, target, 0, privot);
		}else {
			index = binarySearch(nums, target, privot + 1, nums.length - 1);
		}
		System.out.println(index);
		System.out.println(nums[index]);
	}
	static int  findPrivot(int arr[]) {
		int start = 0;
		int end = arr.length -1;
		while(start < end) {
			int mid = start + (end - start) / 2;

//			if(mid + 1 < end && arr[mid] > arr[mid + 1]) {
//				return mid;
//			}
//			if(mid -1 >= start && arr[mid] < arr[mid - 1]) {
//				return mid - 1;
//			}
			if(arr[start] < arr[mid]){
                start = mid;
            }else if(arr[mid] < arr[end]){
                end = mid ;
            }else {
            	return mid;
            }
            
		}
		return -1;
	}
	
	static int binarySearch(int arr[], int target, int start, int end) {
		while(start <= end) {
			int mid = start + (end - start) / 2;
			
			if(target < arr[mid]) {
				end = mid - 1;
			}else if(target > arr[mid]) {
				start = mid + 1;
			}else {
				return mid;
			}
		}
		return -1;
	}
}





//		int nums[] = {1, 3};
//		int target = 2;
//		
//		int start = 0;
//        int end = nums.length - 1;
//
//        while(start < end){
//            int mid = start + (end - start) / 2;
//
//            if(nums[start] < nums[mid]){
//                start = mid;
//            }else if(nums[end] > nums[mid]){
//                end = mid ;
//            }else {
//            	System.out.println(mid);
//            	break;
//            }
//        }
//        System.out.println("completed");
//        int greatest = start;
//        int smalest = end;
//        System.out.println("greatest => " + nums[greatest]);
//        System.out.println("smalest => " + nums[smalest]);
//        
//        if(target >= nums[0] && target <= nums[start]) {
//        	end = start;
//        	start = 0;
//        	System.out.println("option 1");
//        }else if(target >= nums[end] && target <= nums[nums.length-1]){
//        	start = end;
//        	end = nums.length - 1;
//        	System.out.println("option 2");
//        }else {
//        	System.out.println("target not found inside the array");
//        	return;
//        }
//        
//        while(start <= end) {
//        	int mid = start + (end - start) / 2;
//        	
//        	if(nums[mid] < target) {
//        		start = mid;
//        	}else if(nums[mid] > target) {
//        		end = mid;
//        	}else {
//        		System.out.println("target found in  -> " + mid);
//        		System.out.println("element is -> " + nums[mid]);
//        		return;
//        	}
//        }
//        System.out.println("target not found");
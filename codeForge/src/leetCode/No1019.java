package leetCode;

import java.util.*;

public class No1019 {

    // Helper method to convert array to linked list
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Helper method to print result array
    public void printArray(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        No1019 obj = new No1019();

        int[] input = {2,7,4,3,5};
        ListNode head = obj.arrayToList(input);

        int[] result = obj.nextLargerNodes(head);

        obj.printArray(result);
    }

    // Method to find next greater node values
    public int[] nextLargerNodes(ListNode head) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        while(head != null) {
        	int value = head.val;
        	ListNode current = head.next;
        	while(current != null) {
        		if(current.val > value) {
        			list.add(current.val);
        			value = Integer.MAX_VALUE;
        			break;
        		}        
        		current = current.next;
        	}
        	if(value != Integer.MAX_VALUE) list.add(0);
        	head = head.next;        	
        }
        int arr[] = new int[list.size()];
        int index = 0;
        for(int a : list) {
        	arr[index++] = a;
        }
        return arr;
    }
}
//sucessfull
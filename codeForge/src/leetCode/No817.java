package leetCode;

import java.util.*;

public class No817 {

    // Convert an array to a linked list
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Print the linked list
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No817 obj = new No817();

        int[] headArr = {0,1,2,3,4};
        int[] nums = {0,3,1,4};

        ListNode head = obj.arrayToList(headArr);
        int result = obj.numComponents(head, nums);

        System.out.println("Connected components: " + result);
    }

    // Method to be implemented
    public int numComponents(ListNode head, int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();
        for(int a:nums) set.add(a);
        
        System.out.println(set);
        
        ListNode prev = null;
        ListNode current = head;
        ListNode next = head;
        
        int components = 1;
        while(current != null) {
        	next = current.next;
        	if(!set.contains(current.val)) {
        		if(prev != null)prev.next = null;
        		current.next = null;
        		components++;
        	}
        	prev = current;
        	current = next;
        }
        return components;
    }
}
//failed
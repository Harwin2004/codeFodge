package leetCode;

import java.util.HashSet;

public class No3217 {

    // Helper: Convert array to Linked List
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Helper: Print Linked List
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No3217 obj = new No3217();

        int[] nums = {1, 2, 3}; // Values to remove
        int[] inputList = {1, 2, 3, 4, 5}; // Linked list values

        ListNode head = obj.arrayToList(inputList);
        System.out.print("Original List: ");
        obj.printList(head);

        ListNode result = obj.deleteNodes(head, nums);
        System.out.print("Modified List: ");
        obj.printList(result);
    }

    public ListNode deleteNodes(ListNode head, int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();
        for(int a : nums) set.add(a);
        
        ListNode current = head;
        ListNode prev = null;
        ListNode next = head;
        while(current != null) {
        	next = next.next;
        	if(set.contains(current.val)) {
        		if(prev == null) head = next;
        		else prev.next = next;
        	}else {
        		if(prev == null) prev = current;
        		else prev = current;
        	}
        	current = next;
        }
        return head;
    }
}
//sucessfull
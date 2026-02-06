package leetCode;

import java.util.ArrayList;

public class No234 {

    // Helper to build a linked list from an array
    public static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Helper to print a linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No234 obj = new No234();

        int[] input = {1, 2}; // You can change to {1,2} to test false case
        ListNode head = buildList(input);

        System.out.print("Input List: ");
        printList(head);

        boolean result = obj.isPalindrome(head);
        System.out.println("Is Palindrome: " + result);
    }
    
    // Method to implement
    public boolean isPalindrome(ListNode head) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        
        ListNode current = head;
        while(current != null) {
        	list.add(current.val);
        	current = current.next;
        }
        System.out.println(list);
        int last = list.size()-1;
        for(int i=0 ; i<list.size()/2 ; i++) {
        	if(list.get(i) != list.get(last-i)) {
        		return false;
        	}
        }
        
        return true;
    }
}
//sucessfull
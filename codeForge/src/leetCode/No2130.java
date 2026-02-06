package leetCode;

import java.util.ArrayDeque;

public class No2130 {

    // Utility: Convert array to linked list
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Utility: Print linked list
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    // Main method to test
    public static void main(String[] args) {
    	No2130 obj = new No2130();

        int[] input = {5, 4, 2, 1};
        ListNode head = obj.arrayToList(input);

        obj.printList(head); // optional: visualize list
        int result = obj.pairSum(head);
        System.out.println("Maximum Twin Sum: " + result);
    }
    

    // Method to calculate the maximum twin sum
    public int pairSum(ListNode head) {
        ListNode current = head;
        ListNode next = head;
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        
        while(next.next != null && next.next.next !=null) {
        	stack.push(current.val);
        	next = next.next.next;
        	current = current.next;
        }
        
        int max = Integer.MIN_VALUE;
        stack.push(current.val);
        current = current.next;
        
        System.out.println(stack);
        
        while(current != null) {
        	int sum = stack.pop() + current.val;
        	max = Math.max(max, sum);
        	current = current.next;
        }
        System.out.println(max);
        return max;
    }
}
//sucessfull
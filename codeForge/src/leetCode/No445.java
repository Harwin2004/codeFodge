package leetCode;

import java.util.ArrayDeque;

public class No445 {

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
        No445 obj = new No445();

        int[] arr1 = {7, 2, 4, 3};
        int[] arr2 = {5, 6, 4};

        ListNode l1 = obj.arrayToList(arr1);
        ListNode l2 = obj.arrayToList(arr2);

        ListNode result = obj.addTwoNumbers(l1, l2);

        obj.printList(result);
    }
    
    // Method to add two numbers (logic not implemented)
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ArrayDeque<ListNode> stack1 = new ArrayDeque<ListNode>();
        ArrayDeque<ListNode> stack2 = new ArrayDeque<ListNode>();
        
        parsing(l1, stack1);
        parsing(l2, stack2);
        
        if(stack2.size() > stack1.size()) {
        	ArrayDeque<ListNode> temp = stack1;
        	stack1 = stack2;
        	stack2 = temp;
        }
        
        int carry = 0;
        ListNode dummy = new ListNode(0);
        ListNode last = null;
        while(!stack1.isEmpty()) {
        	ListNode a = stack1.pop();
        	ListNode b = stack2.isEmpty() ? dummy : stack2.pop();
        	
        	int sum = a.val + b.val + carry;
        	carry = 0;
        	if(sum >= 10) {
        		sum %=10;
        		carry++;
        	}
        	a.val = sum;
        	last = a;
        }
        if(carry == 1) {
        	ListNode temp = new ListNode(1);
        	temp.next = last;
        	last = temp;
        }
        
        
        
        return last;
    }
    
    static void parsing(ListNode head, ArrayDeque<ListNode> stack) {
    	while(head != null) {
    		stack.push(head);
    		head = head.next;
    	}
    }
}
//sucessfull
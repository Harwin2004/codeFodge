package leetCode;

import java.util.ArrayDeque;
import java.util.Deque;

public class No61 {

    // Utility method to build a linked list from an array
    public static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Utility method to print the linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No61 obj = new No61();

        int[] input = {1, 2, 3, 4, 5};
        int k = 2;
        ListNode head = buildList(input);

        ListNode rotated = obj.rotateRight(head, k);
        printList(rotated);
    }
    
    public ListNode rotateRight(ListNode head, int k) {
    	Deque<ListNode> queue = new ArrayDeque<ListNode>();
    	parsing(head, queue);
    	for(ListNode node : queue) {
    		System.out.println(node.val);
    	}
    	
    	k %= queue.size(); 
    	
    	while(k != 0) {
    		ListNode firstNode = queue.getFirst();
    		ListNode lastNode = queue.getLast();
    		queue.removeLast();
    		queue.addFirst(lastNode);
    		ListNode SecondLasttNode = queue.getLast();
    		SecondLasttNode.next = null;
    		lastNode.next = firstNode;
    		head = lastNode;
    		k--;
    	}
        return head;
    }
    
    static void parsing(ListNode head, Deque<ListNode> queue) {
    	while(head != null) {
    		queue.addLast(head);
    		head = head.next;
    	}
    }
}

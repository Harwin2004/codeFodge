package leetCode;

import java.util.ArrayDeque;
import java.util.Deque;

public class No430 {

	static class Node {
	    public int val;
	    public Node prev;
	    public Node next;
	    public Node child;

	    public Node(int val) {
	        this.val = val;
	    }
	}

    // Helper: Build the multilevel doubly linked list from array representation
    public Node buildList(int[][] levels) {
        if (levels.length == 0) return null;

        Node[] heads = new Node[levels.length];

        // Create all levels
        for (int i = 0; i < levels.length; i++) {
            int[] level = levels[i];
            if (level == null || level.length == 0) continue;

            Node dummy = new Node(0);
            Node curr = dummy;
            for (int val : level) {
                curr.next = new Node(val);
                curr.next.prev = curr;
                curr = curr.next;
            }
            heads[i] = dummy.next;
        }

        // Manually assign children for nested test cases (customize this if needed)
        // Example setup: node 3 (index 2 of level 0) gets child pointing to head of level 1
        // You should adjust child pointers based on actual example
        // Example: heads[0].next.next.child = heads[1];

        return heads[0]; // Return head of level 0
    }

    // Helper: Print a single-level doubly linked list
    public void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.next != null) System.out.print(" <-> ");
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No430 obj = new No430();

        // Level arrays (example based on problem description)
        int[][] levels = {
            {1, 2, 3, 4, 5, 6},  // level 0
            {7, 8, 9, 10},       // child of node 3
            {11, 12}             // child of node 8
        };

        Node head = obj.buildList(levels);

        // Manually set child connections (customized for this structure)
        head.next.next.child = obj.buildList(new int[][]{{7, 8, 9, 10}});
        head.next.next.child.next.child = obj.buildList(new int[][]{{11, 12}});

        Node flattened = obj.flatten(head);
        obj.printList(flattened);
    }
    
	
    // Main flatten function (no logic here)
    public Node flatten(Node head) {
    	ArrayDeque<Node> stack = new ArrayDeque<No430.Node>();
    	Node prev[] = new Node[1];
        parsing(head, stack, prev);
        return head;
    }
    
    static void parsing(Node head, ArrayDeque<Node> stack, Node prev[]) {
        Node current = head;
        while(current != null || stack.size() != 0) {
        	if(current == null) {
        		System.out.println(stack.peek());
        		Node next = stack.pop();
        		prev[0].next = next;
        		next.prev = prev[0];
        		current = next;
        		continue;
        	}
        	System.out.println(current.val);
        	System.out.println(prev[0] != null ? prev[0].val : null);
        	System.out.println();
        	if(current.child != null) {
        		if(current.next != null) stack.push(current.next);
        		current.next = current.child;
        		current.child.prev = current;
        	}
        	prev[0] = current;
        	current = current.next;
        }
    }
}
//sucessfull
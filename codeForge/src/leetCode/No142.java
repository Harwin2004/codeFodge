package leetCode;

import java.util.*;

public class No142 {

    // Helper to build linked list with a cycle
    public static ListNode buildList(int[] vals, int pos) {
        if (vals.length == 0) return null;

        ListNode head = new ListNode(vals[0]);
        ListNode curr = head;
        ListNode cycleEntry = null;

        for (int i = 1; i < vals.length; i++) {
            curr.next = new ListNode(vals[i]);
            curr = curr.next;
            if (i == pos) {
                cycleEntry = curr;
            }
        }

        if (pos == 0) {
            cycleEntry = head;
        }

        if (pos != -1) {
            curr.next = cycleEntry; // create cycle
        }

        return head;
    }

    public static void printCycleStart(ListNode node) {
        if (node == null) {
            System.out.println("No cycle");
        } else {
            System.out.println("Cycle starts at node with value: " + node.val);
        }
    }

    public static void main(String[] args) {
    	No142 obj = new No142();

    	int[] vals = {3, 2, 0, -4};
        int pos = 1;

        ListNode head = buildList(vals, pos);
        ListNode startNode = obj.detectCycle(head);
        printCycleStart(startNode);
    }
    

    public ListNode detectCycle(ListNode head) {
    	HashSet<ListNode> set = new HashSet<>();
        ListNode current = head;
        
        while(current != null && !set.contains(current)) {
        	set.add(current);
        	current = current.next;
        }
        
        if(current == null) return null;
        else return current;
    }
}

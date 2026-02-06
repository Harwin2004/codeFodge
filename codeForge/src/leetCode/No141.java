package leetCode;

import java.util.ArrayList;

public class No141 {

    // Optional: helper to create a list with a cycle for testing
    public static ListNode createListWithCycle(int[] vals, int pos) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        ListNode cycleNode = null;

        for (int i = 0; i < vals.length; i++) {
            ListNode newNode = new ListNode(vals[i]);
            tail.next = newNode;
            tail = tail.next;
            if (i == pos) cycleNode = newNode;
        }

        if (pos != -1) {
            tail.next = cycleNode;
        }

        return dummy.next;
    }

    public static void main(String[] args) {

        // Example 1: [3,2,0,-4], pos = 1
        int[] arr = {1};
        int pos = -1;
        ListNode head = createListWithCycle(arr, pos);
        System.out.println(No141.hasCycle(head));  // Output: true
    }
    
    public static boolean hasCycle(ListNode head) {
    	ArrayList<ListNode> list = new ArrayList<>();
        ListNode current = head;

        if(current == null || current.next == null) {
    		return false;
    	}

        while(!(current.next == null) && !(list.contains(current))){
            list.add(current);
            current = current.next;
            if(current.next == null){
                return false;
            }
        }

        return true;
    }
}
//sucessfull
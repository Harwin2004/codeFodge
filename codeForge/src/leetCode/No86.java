package leetCode;

public class No86 {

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
    	No86 obj = new No86();

        int[] input = {1,1};
        int x = 1;
        ListNode head = buildList(input);

        ListNode result = obj.partition(head, x);
        printList(result);
    }
    

    public ListNode partition(ListNode head, int x) {
        ListNode lessThanX = null;
        ListNode greaterThanX = null;
        ListNode current = head;
        ListNode dummy = null;
        
        while(current != null) {
        	if(current.val<x) {
        		if(lessThanX == null) {
        			lessThanX = current;
        			head = current;
        		}
        		else {
        			lessThanX.next = current;
        			lessThanX = current;
        		}
        	}else {
        		if(greaterThanX == null) {
        			greaterThanX = current;
        			dummy = current;
        		}
        		else {
        			greaterThanX.next = current;
        			greaterThanX = current;
        		}
        	}
        	current = current.next;
        	if(greaterThanX != null)greaterThanX.next = null;
        	if(lessThanX != null)lessThanX.next = null;
        }
        if(lessThanX != null)lessThanX.next = dummy;
        else return dummy;
        return head;
    }
}
//sucessfull
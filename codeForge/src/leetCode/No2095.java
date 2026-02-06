package leetCode;

public class No2095 {

    // Utility method to convert an array to linked list
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int val : arr) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }

    // Utility method to print the linked list
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    // Main method to test the implementation
    public static void main(String[] args) {
    	No2095 obj = new No2095();

        int[] input = {1, 3, 4, 7, 1, 2, 6};
        ListNode head = obj.arrayToList(input);

        ListNode result = obj.deleteMiddle(head);
        obj.printList(result);
    }

    // Method to delete the middle node
    public ListNode deleteMiddle(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        ListNode next = head;
        
        while(next.next != null && next.next.next != null) {
        	next = next.next.next;
        	prev = current;
        	current = current.next;
        }
        if(next.next != null) {
        	prev = current;
        	current = current.next; 
        	next = next.next;
        }
        prev.next = prev.next.next;
        System.out.println(current.val);
        System.out.println(next.val);
        return head;
    }
}
//sucessfull
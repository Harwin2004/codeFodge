package leetCode;

public class No206 {

    // Method to implement
    public ListNode reverseList(ListNode head) {
        
    	ListNode prev = null;
    	ListNode current = head;
    	ListNode next = head;
    	
    	while(next != null) {
    		next = next.next;
    		current.next = prev;
    		prev = current;
    		current = next;
    	}
    	head = prev;
    	
        return head;
    }

    // Helper method to build a linked list from an array
    public static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int val : arr) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }

    // Helper method to print the linked list
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No206 obj = new No206();

        int[] input = {1, 2, 3, 4, 5};
        ListNode head = buildList(input);

        System.out.print("Original List: ");
        printList(head);

        ListNode reversed = obj.reverseList(head);

        System.out.print("Reversed List: ");
        printList(reversed);
    }
}

package leetCode;

public class No876 {

    // Helper method to build a linked list from an array
    public static ListNode buildList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode current = head;
        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }
        return head;
    }

    // Helper method to print the linked list from a given node
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No876 solution = new No876();

        int[] input = {1,2,3,4,5,6}; // You can test with different lengths
        ListNode head = buildList(input);

        ListNode middle = solution.middleNode(head);
        printList(middle); // Expected: prints second half of the list
    }
    
    // Method to return the middle of the linked list
    public ListNode middleNode(ListNode head) {
        ListNode once = head;
        ListNode twice = head;
        
        while(twice.next != null && twice.next.next != null) {
        	System.out.println(twice.val);
        	once = once.next;
        	twice = twice.next.next;
        }
        if (twice.next != null) once = once.next;
        return once;
    }
}
//sucessfull
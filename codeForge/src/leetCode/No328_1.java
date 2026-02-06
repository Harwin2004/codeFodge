package leetCode;

public class No328_1 {

    // Helper method to build linked list from array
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

    // Helper method to print the list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] input = {0,1,2,3,4,5,6};
        ListNode head = buildList(input);

        No328_1 obj = new No328_1();
        ListNode result = obj.oddEvenList(head);

        printList(result);
    }
    
    // Function to reorder the list: all odd-index nodes followed by even-index nodes
    public ListNode oddEvenList(ListNode head) {
        ListNode even = head;
        ListNode odd = head.next;
        ListNode oddHead = head.next;
        ListNode evenHead = head;
        
        while(even.next != null && odd.next !=null) {
    		if(even.next.next != null) {
    			even.next = even.next.next;
            	even = even.next;
    		}
        	if(odd.next !=null) {
        		odd.next = odd.next.next;
        		odd = odd.next;	
        	}
        }
        even.next = oddHead;
    	return evenHead;
    	
    }
}
//sucessfull
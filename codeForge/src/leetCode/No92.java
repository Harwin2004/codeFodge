package leetCode;

public class No92 {

    // Utility method to create a linked list from an array
    public static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int v : values) {
            current.next = new ListNode(v);
            current = current.next;
        }
        return dummy.next;
    }

    // Utility method to print a linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No92 obj = new No92();
        int[] input = {1, 2, 3, 4, 5};
        int left = 2, right = 4;

        ListNode head = buildList(input);
        ListNode result = obj.reverseBetween(head, left, right);
        printList(result);
    }
    

    public ListNode reverseBetween(ListNode head, int left, int right) {
        
    	ListNode current = head;
    	ListNode beforeStarting = head;
    	ListNode starting = null;
    	ListNode ending = null;
    	int size = 1;
    	
    	while(current != null) {
    		if(size == left-1) beforeStarting = current;
    		if(size == left) starting = current;
    		if(size == right) ending = current.next;
    		current = current.next;
    		size++;
    	}
    	
    	ListNode[] values = reverse(starting, ending);
    	
    	if(beforeStarting != null) beforeStarting.next = values[0];
    	if(values[1] != null) values[1].next = ending;
    	
    	if(starting == head) return values[0];
    	return head;
    }
    
    static ListNode[] reverse(ListNode starting, ListNode ending) {
    	ListNode prev = null;
    	ListNode current = starting;
    	ListNode next = starting;
    	
    	while(current != ending) {
//    		System.out.println(current.val);
    		next = next.next;
    		current.next = prev;
    		prev = current;
    		current = next;
    	}
    	return new ListNode[] {prev, starting};
    }
}
//sucessfull
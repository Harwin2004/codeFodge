package leetCode;

public class No2816 {

    // Helper: Convert array to Linked List
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Helper: Print Linked List
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No2816 obj = new No2816();
        int[] input = {1,3,9}; // change this input as needed
        ListNode head = obj.arrayToList(input);

        obj.printList(head); // Optional: print input
        ListNode result = obj.doubleIt(head);
        obj.printList(result); // Output after doubling
    }
    

    public ListNode doubleIt(ListNode head) {
    	ListNode rev = reverse(head);
    	ListNode current = rev;
    	ListNode prev = null;
        
        int carry = 0;
        while(current != null) {
        	int value = (current.val * 2) + carry;
        	carry = 0;
        	if(value >= 10) {
        		carry= value/10;
        		value %= 10;
        	}
        	current.val = value;
        	prev = current;
        	current = current.next;
        }
        if(carry != 0) prev.next = new ListNode(carry);
        
        head = reverse(rev);
        return head;
    }
    
    static ListNode reverse(ListNode head) {
    	ListNode prev = null;
    	ListNode current = head;
    	ListNode next = head;
    	
    	while(current != null) {
    		next = next.next;
    		current.next = prev;
    		prev = current;
    		current = next;
    	}
    	
    	return prev;
    }
}
//sucessfull
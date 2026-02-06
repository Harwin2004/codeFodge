package leetCode;

public class No2074 {

    // Utility: Convert array to linked list
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int num : arr) {
            curr.next = new ListNode(num);
            curr = curr.next;
        }
        return dummy.next;
    }

    // Utility: Print linked list
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    // Main method for testing
    public static void main(String[] args) {
        No2074 obj = new No2074();

        int[] input = {5,2,6,3,9,1,7,3,8,4};
        ListNode head = obj.arrayToList(input);

        ListNode result = obj.reverseEvenLengthGroups(head);
        obj.printList(result);
    }
    

    // Method to reverse nodes in even-length groups
    public ListNode reverseEvenLengthGroups(ListNode head) {
    	ListNode current = head;
        ListNode prev = null;
        ListNode next = head;
        int group = 1;
        while(current != null) {
        	System.out.println(current.val);
        	next = next.next;
        	listReverse(head, prev, next, group);
        	current = current.next;
        	group++;
        }
        return null;
    }
    
    static ListNode listReverse(ListNode head, ListNode previous, ListNode after, int group) {
    	if(group %2 == 0) {
    		System.out.println("its even");
    		ListNode prev = null;
    		ListNode current = head;
    		ListNode next = head;
    		int index = 1;
    		while(index <= group && current != null) {
    			next = next.next;
    			current.next = prev;
    			prev= current;
    			current = next;
    			index++;
    		}
    		if(previous != null )previous.next = prev;
    		head.next = after;
    	}else {
    		System.out.println("its odd");
    		int index = 1;
    		while(index <= group) {
    			head = head.next;
    			index++;
    		}
    	}
    	return head;
    }
}
//failed cant understand
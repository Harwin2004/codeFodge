package leetCode;

public class No19 {

    // Utility to build linked list from array
    public static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }

        return dummy.next;
    }

    // Utility to print linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No19 sol = new No19();
        int[] arr = {1,2,3,4,5};
        int n = 2;

        ListNode head = buildList(arr);
        ListNode result = sol.removeNthFromEnd(head, n);
        printList(result);
    }
    

    public ListNode removeNthFromEnd(ListNode head, int n) {
        
    	
    	if(head.next == null) return null;
    	ListNode current = head;
    	ListNode prev = null;
    	boolean flag = false;
    	int size = 1;
    	
    	while(current != null) {
    		System.out.println(current.val + "  ----  " + size);
    		if(flag) {
    			prev = prev.next;
    		}
    		if(size > n && !flag) {
    			prev = head;
    			flag = true;
    		}
    		current = current.next;
    		size++;
    	}
    	System.out.println();
    	System.out.println(prev.val);
    	prev.next = prev.next.next;
        return head;
    }
}
//sucessfull
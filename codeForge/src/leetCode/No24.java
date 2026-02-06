package leetCode;

public class No24 {

    // Utility to build a linked list from an array
    public static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Utility to print a linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No24 obj = new No24();

        int[] input = {1, 2, 3,4,5};
        ListNode head = buildList(input);

        ListNode result = obj.swapPairs(head);
        printList(result);
    }

    public ListNode swapPairs(ListNode head) {
        ListNode current = head;
        ListNode prev = null;
        ListNode last = null;
        boolean isSwapped = true;
        int size = 1;
        
        while(current != null) {
        	System.out.println(current.val);
        	prev = current;
        	current = current.next;
        	size++;
        	System.out.println("size -> " + size);
        	
        	if(size == 2 && current != null) {
        		prev.next = current.next;
        		current.next = prev;
        		prev = current;
        		current = current.next;
//        		System.out.println("current -> " + current.val);
//        		System.out.println("previus -> " + prev.val);
        		size = 0;
        		if(!isSwapped) {
//        			System.out.println("last -> " + last.val);
//        			System.out.println("current -> " + current.val);
        			last.next = prev;
        		}
        		if(isSwapped) {
        			head = prev;
        			isSwapped = false;
        		}
        		last = current;
        	}
        }
        return head;
    }
}
//sucessfull
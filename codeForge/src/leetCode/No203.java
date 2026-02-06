package leetCode;

public class No203 {

    // Helper method to create a linked list from an array
    public static ListNode createList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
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
        No203 obj = new No203();

        int[] inputArr = {};
        int valToRemove = 1;

        ListNode head = createList(inputArr);
        System.out.print("Original list: ");
        printList(head);

        ListNode updatedHead = obj.removeElements(head, valToRemove);
        System.out.print("After removal: ");
        printList(updatedHead);
    }
    
	// You will implement this
	public ListNode removeElements(ListNode head, int val) {
		if(head == null || (head.next ==null && head.val == val)) {
			return null;
		}
	   ListNode c1 = head.next;
	   ListNode c2 = head;
	   
	   while(c1 != null) {
		   System.out.println(c2.val + ", " + c1.val);
		   if(c1.val == val) {
			   if(c1.next == null) {
				   c2.next = null;
				   c1 = null;
			   }else {
				   c1 = c1.next;
				   c2.next = c1;
			   }
		   }else {
			   c2 = c1;
			   c1 = c1.next;
		   }
	   }
	   return head;
	}
}


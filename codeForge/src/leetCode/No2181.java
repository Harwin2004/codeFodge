package leetCode;

public class No2181 {

    // Utility method to build linked list from array
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int num : arr) {
            curr.next = new ListNode(num);
            curr = curr.next;
        }
        return dummy.next;
    }

    // Utility method to print linked list
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No2181 obj = new No2181();

        int[] input = {0, 3, 1, 0, 4, 5, 2, 0};
        ListNode head = obj.arrayToList(input);

        obj.printList(head); // Optional: visualize input list
        ListNode result = obj.mergeNodes(head);
        obj.printList(result); // Output result list
    }

    public ListNode mergeNodes(ListNode head) {
        ListNode current = head;
        ListNode prev = null;
        int sum = 0;
        
        while(current != null) {
        	if(current.val == 0) sum = 0;
        	else sum += current.val;
        	
        	if(current.next != null && current.next.val == 0) {
        		
        		if(prev == null) head = current;
        		else prev.next = current;
        		
        		current.val = sum;
    			prev = current;
        	}
        	current = current.next;
        }
        prev.next = null;
        return head;
    }
}
//sucessfull
package leetCode;

public class No82 {

    // Helper: Convert array to linked list
    public ListNode arrayToLinkedList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode current = head;
        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }
        return head;
    }

    // Helper: Print linked list
    public void printLinkedList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No82 obj = new No82();

        int[] arr = {1,1};
        ListNode head = obj.arrayToLinkedList(arr);

        ListNode result = obj.deleteDuplicates(head);
        obj.printLinkedList(result);
    }
    

    public ListNode deleteDuplicates(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        while(current != null && current.next != null) {
        	if(current.val != current.next.val) {
        		prev = current;
        		current = current.next;
        	}else {
        		int duplicate = current.val;
        		while(current != null ) {
        			if(current.val == duplicate) current = current.next;
        			else break;
        		}
        		System.out.println(current);
        		if(prev != null) prev.next = current;
        		else head = current;
        	}
        }
        //System.out.println(prev.val);
        return head;
    }
}
//sucessfull
package leetCode;

public class No2 {

    // Utility method to build a linked list from array
    public static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }

        return dummy.next;
    }

    // Utility method to print linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No2 sol = new No2();

        int[] arr1 = {2,4,9};
        int[] arr2 = {5,6,4,9};

        ListNode l1 = buildList(arr1);
        ListNode l2 = buildList(arr2);

        ListNode result = sol.addTwoNumbers(l1, l2);
        printList(result);
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    	int carry = 0;
    	ListNode current1 = l1;
    	ListNode current2 = l2;
    	ListNode prev = null;
    	ListNode dummy = new ListNode(0);
    	boolean flag = true;
    	
    	while(current1 != null) {
    		if(current2 == null) current2 = dummy;
    		System.out.print(current1.val + "  -----   ");
    		System.out.print(current2.val + "  -----    ");
    		if(flag)current1.val += current2.val;
    		current1.val += carry;
    		carry = 0;
    		if(current1.val >=10) {
    			carry++;
    			current1.val %=10;
    		}
    		System.out.println(carry);
    		if(current1.next == null && current2.next != null) {
    			current1.next = current2.next;
    			flag = false;
    		}
    		prev = current1;
    		current1 = current1.next;
    		current2 = current2.next;
    	}
    	if(carry == 1) {
    		prev.next = new ListNode(1);
    	}
    	return l1;
    	
    }
    
}
//sucessfull
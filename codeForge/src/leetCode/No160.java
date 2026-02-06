package leetCode;

public class No160 {

	
	// Utility to create a list from array
    private static ListNode createList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int val : values) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }

    // Attach 'common' list after 'skip' nodes in base list
    private static void attachAt(ListNode head, int skip, ListNode common) {
        while (skip-- > 0 && head != null) {
            head = head.next;
        }
        if (head != null) {
            head.next = common;
        }
    }

    public static void main(String[] args) {
        // Sample input: intersectVal = 8, listA = [4,1,8,4,5], listB = [5,6,1,8,4,5], skipA = 2, skipB = 3

        int[] listA = {4, 1};
        int[] listB = {5, 6, 1};
        int[] common = {8, 4, 5};
        int skipA = 2;
        int skipB = 3;

        // Create individual parts
        ListNode headA = createList(listA);
        ListNode headB = createList(listB);
        ListNode commonList = createList(common);

        // Attach the common part to list A and list B
        attachAt(headA, skipA, commonList);
        attachAt(headB, skipB, commonList);

        // Call your solution function (not included here)
        No160 solution = new No160();
        ListNode intersection = solution.getIntersectionNode(headA, headB); // You implement this

        if (intersection != null) {
            System.out.println("Intersected at '" + intersection.val + "'");
        } else {
            System.out.println("No intersection");
        }
    }

    

    // ✨ Implement this in your code
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
    	ListNode current1 = headA;
    	
    	
    	while(current1 != null) {
    		ListNode current2 = headB;
    		while(current2 != null) {
    			System.out.println(current1.val + " == " + current2.val + " => " + (current1.val == current2.val));
    			if(current1 == current2) {
    				return current1;
    			}
    			current2 = current2.next;
    		}
    		System.out.println(current1.val);
    		current1 = current1.next;
    		
    	}
    	
    	return null;
    }
}
//sucessfull
package leetCode;

public class No1669 {

    // Convert an array to a linked list
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int val : arr) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }

    // Print a linked list
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No1669 obj = new No1669();

        int[] arr1 = {10, 1, 13, 6, 9, 5};
        int[] arr2 = {1000000, 1000001, 1000002};
        int a = 3, b = 4;

        ListNode list1 = obj.arrayToList(arr1);
        ListNode list2 = obj.arrayToList(arr2);

        ListNode result = obj.mergeInBetween(list1, a, b, list2);
        obj.printList(result);
    }
    
    // Method to merge list2 into list1 between positions a and b
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode current = list1;
        ListNode start = null;
        ListNode end = null;
        
        int index = 0;
        while(current != null) {
        	System.out.println(current.val);
        	if(index + 1 == a) start = current;
        	if(index == b) end = current.next;
        	current = current.next;
        	index++;
        }
        System.out.println();
        System.out.println();
        ListNode list2End = null;
        current = list2;
        while(current != null) {
        	System.out.println(current.val);
        	list2End = current;
        	current = current.next;
        }
        start.next = list2;
        list2End.next = end;
        return list1;
    }
}
//sucessfull
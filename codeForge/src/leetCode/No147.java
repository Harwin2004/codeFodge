package leetCode;

import java.util.ArrayList;

public class No147 {

    // Helper: Convert array to linked list
    public ListNode arrayToList(int[] arr) {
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
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No147 obj = new No147();

        int[] input = {4, 2, 1, 3};
        ListNode head = obj.arrayToList(input);

        ListNode sorted = obj.insertionSortList(head);
        obj.printList(sorted);
    }
    

    public ListNode insertionSortList(ListNode head) {
    	ArrayList<ListNode> list = new ArrayList<ListNode>();
        while(head != null) {
        	list.add(head);
        	head = head.next;
        }
        list.sort((a,b)-> Integer.compare(a.val, b.val));
        int i=0;
        for(i=1 ; i<list.size() ; i++) {
        	list.get(i-1).next = list.get(i);
        }
        list.get(i-1).next = null;
     
        return head = list.get(0);
    }
}
//sucessfull
package leetCode;

import java.util.ArrayList;

public class No143 {

    // Helper method to build a linked list from array
    public static ListNode buildList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode curr = head;
        for (int i = 1; i < arr.length; i++) {
            curr.next = new ListNode(arr[i]);
            curr = curr.next;
        }
        return head;
    }

    // Helper method to print a linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        ListNode head = buildList(arr);

        No143 obj = new No143();
        obj.reorderList(head);

        printList(head);
    }
    

    public void reorderList(ListNode head) {
        ArrayList<ListNode> list = new ArrayList<ListNode>();
        parsing(head, list);
        System.out.println(list);
        int i=0;
        int j=list.size()-1;
        ListNode prev = null;
        while(i<=j) {
        	ListNode first = list.get(i);
        	ListNode second = list.get(j);
        	
        	if(i == j) {
        		prev.next = first;
        		prev = first;
        	}
        	
        	if(prev != null) prev.next = first;
        	first.next = second;
        	prev = second;
        	i++;
        	j--;
        }
        prev.next = null;
        
    }
    
    static void parsing(ListNode head, ArrayList<ListNode> list) {
    	while(head != null) {
    		list.add(head);
    		head = head.next;
    	}
    }
}
//sucessfull
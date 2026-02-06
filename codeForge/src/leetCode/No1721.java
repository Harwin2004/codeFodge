package leetCode;

import java.util.ArrayList;

public class No1721 {

    // Convert array to linked list
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Print linked list
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        No1721 obj = new No1721();

        int[] arr = {1,2};
        int k = 1;

        ListNode head = obj.arrayToList(arr);
        ListNode result = obj.swapNodes(head, k);

        obj.printList(result);
    }
    
    // Method to swap kth node from beginning and end
    public ListNode swapNodes(ListNode head, int k) {
    	ArrayList<ListNode> list = new ArrayList<ListNode>();
        ListNode current = head;
        while(current != null) {
        	list.add(current);
        	current = current.next;
        }
        k--;
        ListNode A = list.get(k);
        ListNode B = list.get(list.size()-k-1);
        
        if(k==0) {
        	B.next = A.next;
        	list.get(list.size()-k-2).next = A;
        	A.next = null;
        	head = B;
        }else {
        	list.get(k-1).next = B;
        	list.get(list.size()-k-2).next = A;
        	ListNode temp = A.next;
        	A.next = B.next;
        	B.next = temp;
        }
        return head;
    }
}
//failed
package leetCode;

import java.util.ArrayList;

public class No2058 {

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
    	No2058 obj = new No2058();

        int[] arr = {5, 3, 1, 2, 5, 1, 2};
        ListNode head = obj.arrayToList(arr);

        obj.printList(head);
        int[] result = obj.nodesBetweenCriticalPoints(head);

        System.out.println("Min Distance: " + result[0]);
        System.out.println("Max Distance: " + result[1]);
    }
    

    // Method to find min and max distance between critical points
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        ListNode prev = head;
    	ListNode current = head.next;
    	ListNode next = head.next.next;
    	
    	
    	int index = 0;
    	while(next != null) {
    		
    		if(prev.val < current.val && next.val < current.val) list.add(index);
    		else if(prev.val > current.val && next.val > current.val) list.add(index);
    		
    		
    		next = next.next;
    		current = current.next;
    		prev = prev.next;
    		index ++;
    		
    	}
    	System.out.println(list);
    	
    	int min = Integer.MAX_VALUE;
    	int max = list.get(list.size()-1) - list.get(0);
    	
    	int i = 0;
    	int j = 1;
    	while(j<list.size()) {
    		if(min > list.get(j) - list.get(i)) min = list.get(j) - list.get(i);
    		i++;
    		j++;
    	}
        return new int[] {min, max};
    }
}
//sucessfull    			
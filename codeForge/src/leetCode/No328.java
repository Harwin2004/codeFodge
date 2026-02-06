package leetCode;

public class No328 {

    // Helper method to build linked list from array
    public static ListNode buildList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode current = head;
        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }
        return head;
    }

    // Helper method to print the list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] input = {1, 2, 3, 4, 5};
        ListNode head = buildList(input);

        No328 obj = new No328();
        ListNode result = obj.oddEvenList(head);

        printList(result);
    }
    
    // Function to reorder the list: all odd-index nodes followed by even-index nodes
    public ListNode oddEvenList(ListNode head) {
        ListNode odd = null;
        ListNode even = null;
        ListNode current = head;
        ListNode evenHead = null;
        ListNode oddHead = null;
        boolean isEven = false;
        boolean isOdd = false;
        int flag = head.val % 2;
        
        
        while(current != null) {
        	if(current.val % 2 == 0) {
        		if(even == null) {
        			even = current;
        			evenHead = current; 
        		}
        		else {
        			even.next = current;
        			even = current;
        		}
        		isEven = true;
        	}else {
        		if(odd == null) {
        			odd  = current;
        			oddHead = current;
        		}else {
        			odd.next = current;
        			odd = current;
        		}
        		isOdd = true;
        	}
        	current = current.next;
        }
        
        if(flag == 0) {
        	if(isOdd) {
        		even.next = oddHead;
            	odd.next = null;
        	}else{
        		even.next = null;
        	}
        	return evenHead;
        }else {
        	if(isEven) {
        		odd.next = evenHead;
            	even.next = null;
        	}else {
        		odd.next = null;
        	}
        	return oddHead;
        }
    }
}
//worng answer but it can arrang even or odd node based on the starting node is even or odd
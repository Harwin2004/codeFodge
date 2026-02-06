package leetCode;

public class No2807 {

    // Helper: Convert array to Linked List
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Helper: Print Linked List
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No2807 obj = new No2807();
        int[] input = {18, 6, 10, 3};
        ListNode head = obj.arrayToList(input);

        obj.printList(head); // Optional: to visualize the input
        ListNode result = obj.insertGreatestCommonDivisors(head);
        obj.printList(result); // To visualize the output after insertion
    }

    public ListNode insertGreatestCommonDivisors(ListNode head) {
    	ListNode current = head;
    	ListNode next = head;
    	while(current.next != null) {
    		next = next.next;
    		int gcd = findGCD(current.val, current.next.val);
    		System.out.println("gcd of " + current.val + " and " + current.next.val + " -> " + gcd);
    		insert(current, gcd);
    		current = next;
    	}
        return head;
    }
    
    static int findGCD(int a, int b) {
        if (b == 0) return a;
        return findGCD(b, a % b);
    }
    
    static void insert(ListNode head, int data) {
    	ListNode node = new ListNode(data);
    	node.next = head.next;
    	head.next = node;
    }
}
//sucessfull
package leetCode;

public class No237 {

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

    // Helper method to find a node with a specific value
    public static ListNode findNode(ListNode head, int val) {
        while (head != null) {
            if (head.val == val) return head;
            head = head.next;
        }
        return null;
    }

    public static void main(String[] args) {
        int[] input = {4, 5, 1, 9};
        ListNode head = buildList(input);

        // Let's say we want to delete node with value 5
        ListNode nodeToDelete = findNode(head, 5);

        No237 obj = new No237();
        obj.deleteNode(nodeToDelete);

        printList(head);
    }
    

    // Function to delete the given node (not the last one)
    public void deleteNode(ListNode node) {
        while(node.next.next != null) {
        	System.out.println(node.val);
        	node.val = node.next.val;
        	node = node.next;
        }
        node.val = node.next.val;
        node.next = null;
    }
}
//sucessfull
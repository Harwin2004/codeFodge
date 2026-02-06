package leetCode;

public class No1290 {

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

    public static void main(String[] args) {
    	No1290 converter = new No1290();
        
        int[] input = {1, 0, 1};  // Binary: 101
        ListNode head = buildList(input);
        
        int result = converter.getDecimalValue(head);
        System.out.println("Decimal value: " + result);  // Expected: 5 (after adding logic)
    }
    
    // Method to convert binary linked list to integer
    public int getDecimalValue(ListNode head) {
        String binary = "";
        ListNode current = head;
        int count =0;
        
        while(current != null) {
        	binary += current.val ;
        	current = current.next;
        }
        System.out.println(binary); 
        System.out.println(Integer.parseInt(binary, 2));
        return 0;
    }
}
//sucessfull
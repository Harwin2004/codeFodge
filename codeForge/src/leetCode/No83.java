package leetCode;

public class No83 {

    static ListNode arrayToListNode(int[] arr) {
        if (arr.length == 0) return null;

        ListNode head = new ListNode(arr[0]);
        ListNode current = head;

        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }

        return head;
    }


    static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " → ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        int[] arr1 = {};
        
        ListNode list1 = arrayToListNode(arr1);
        ListNode result = removeDuplicate(list1);
        
        printList(result);
    }
    
    static ListNode removeDuplicate(ListNode head) {
    	ListNode current = head;
    	System.out.println(current);
        while(current != null && current.next != null){
        	System.out.println(current);
        	if(current.val == current.next.val){
                if(current.next.next != null){
                    current.next = current.next.next;
                }else{
                    current.next = null;
                    return head;
                }
            }else{
                current = current.next;
            }
            
        }
        return head;
    }
    
    
}

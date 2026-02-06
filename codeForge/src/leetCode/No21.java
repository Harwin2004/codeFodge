package leetCode;

public class No21 {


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
        int[] arr1 = {1,3,5,7};
        int[] arr2 = {1,2,4,6};

        ListNode list1 = arrayToListNode(arr1);
        ListNode list2 = arrayToListNode(arr2);

        ListNode result = sortList(list1, list2);
        printList(result);
    }
    
    static ListNode sortList(ListNode list1, ListNode list2) {
    	ListNode result = new ListNode(0);
    	ListNode head = result;
        ListNode current1 = list1;
        ListNode current2 = list2;
        //System.out.println(current1 +", " + current2);
        while(!(current1 == null || current2 == null)){
        	System.out.println(current1.val + ", " + current2.val);
            if(current1.val <= current2.val){
                result.next = current1;
                result = current1;
                current1 = current1.next;
                
            }else{
                result.next = current2;
                result = current2;
                current2 = current2.next;
            }
            printList(head.next);
        }
        
        if(current1 == null) {
        	result.next = current2;
        }else {
        	result.next = current1;
        }

        return head.next;
    }
    
    
}
//sucessfull

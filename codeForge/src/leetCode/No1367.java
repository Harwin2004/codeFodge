package leetCode;

import java.util.*;

public class No1367 {

    // Convert array to linked list
    public ListNode arrayToList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int val : arr) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }

    // Convert array to binary tree (level-order, nulls allowed)
    public TreeNode arrayToTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode node = queue.poll();
            if (i < arr.length && arr[i] != null) {
                node.left = new TreeNode(arr[i]);
                queue.add(node.left);
            }
            i++;
            if (i < arr.length && arr[i] != null) {
                node.right = new TreeNode(arr[i]);
                queue.add(node.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {
        No1367 obj = new No1367();

        int[] list = {1,4,2,6};
        Integer[] tree = {1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3};

        ListNode head = obj.arrayToList(list);
        TreeNode root = obj.arrayToTree(tree);

        boolean result = obj.isSubPath(head, root);
        System.out.println(result);
    }

    // Method to check if linked list exists as a downward path in the binary tree
    public boolean isSubPath(ListNode head, TreeNode root) {
        boolean arr[] = {false};
        
        parsing(head, root, arr);
        
        return arr[0];
    }
    
    static TreeNode parsing(ListNode head, TreeNode root, boolean flag[]) {
    	if (root == null || flag[0]) return root;
    	
    	if(root.val == head.val) {
    		flag[0] = checking(head, root);
    	}
    	
    	if(root.left != null) parsing(head, root.left, flag);
    	
    	if(root.right != null) parsing(head, root.right, flag);
    	
    	return root;
    }
    
    static boolean checking(ListNode head, TreeNode root) {
    	
    	if(root == null && head != null) return false;
    	
    	if(head.next == null && (root.val == head.val)) return true;
    	
    	if(root.val == head.val) {
    		return checking(head.next, root.left) || checking(head.next, root.right);
    	}else {
    		return false;
    	}
    }
}
//sucessfull
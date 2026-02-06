package leetCode;

import java.util.*;

public class No2331 {

    // Helper to build binary tree from level-order array
    public static TreeNode buildTree(Integer[] arr) {
        if (arr == null || arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode current = queue.poll();

            if (i < arr.length && arr[i] != null) {
                current.left = new TreeNode(arr[i]);
                queue.offer(current.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                current.right = new TreeNode(arr[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {
    	No2331 obj = new No2331();

        Integer[] input1 = {2, 1, 3, null, null, 0, 1}; // Expected output: true
        
        TreeNode root1 = buildTree(input1);

        System.out.println("Tree 1 evaluates to: " + obj.evaluateTree(root1));
    }
    
    // Method to implement
    public boolean evaluateTree(TreeNode root) {
    	int flag = parseTree(root).val;
    	if(flag == 1) return true;
    	else return false;
    }
    
    static TreeNode parseTree(TreeNode root) {
    	if(root == null || root.left == null || root.right == null) return root;
    	
    	if(root.left.left != null) parseTree(root.left);
    	if(root.right.right != null) parseTree(root.right);
    	
    	boolean condition1 = root.left.val == 1 ? true : false;
    	boolean condition2 = root.right.val == 1 ? true : false;
    	
    	if(root.val == 2) root.val = condition1 || condition2 ? 1 : 0;
    	if(root.val == 3) root.val = condition1 && condition2 ? 1 : 0;
    	
    	return root;
    }
}
//sucessfull
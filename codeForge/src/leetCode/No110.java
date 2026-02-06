package leetCode;

import java.util.*;

public class No110 {

    // Helper method to build tree from level-order input (nulls allowed)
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
    	No110 obj = new No110();

        Integer[] input1 = {1,null,2,null,3};

        TreeNode root1 = buildTree(input1);

        System.out.println("Is Balanced (Example 1): " + obj.isBalanced(root1));

    }
    
    // Method to implement
    public boolean isBalanced(TreeNode root) {
        boolean arr[] = {true};
        parseTree(root, 1, 1, arr,root);
        return arr[0];
    }
    
    static TreeNode parseTree(TreeNode root, int depthLeft, int depthRight, boolean arr[], TreeNode parent) {
    	if (root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, depthLeft + 1, depthRight, arr, parent);
    	
    	if(root.right != null) parseTree(root.right, depthLeft, depthRight + 1, arr, parent);
    	
    	System.out.println(root.val + " ---> " + depthLeft + " - " + depthRight + " => " + (depthLeft - depthRight) + " => " + (depthLeft - depthRight < -1));
    	if((depthLeft - depthRight > 1 || depthLeft - depthRight < -1) && ((root.left != null && root.right != null) || root == parent)) arr[0] = false;
    	
    	return root;
    }
}
//failed
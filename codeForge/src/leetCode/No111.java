package leetCode;

import java.util.*;

public class No111 {

    // Helper method to build a tree from level-order array (including nulls)
    public static TreeNode buildTree(Integer[] arr) {
        if (arr == null || arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode node = queue.poll();

            if (i < arr.length && arr[i] != null) {
                node.left = new TreeNode(arr[i]);
                queue.offer(node.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                node.right = new TreeNode(arr[i]);
                queue.offer(node.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {
    	No111 obj = new No111();

        Integer[] input1 = {3, 9, 20, null, null, 15, 7};
        Integer[] input2 = {2, null, 3, null, 4, null, 5, null, 6};

        TreeNode root1 = buildTree(input1);
        TreeNode root2 = buildTree(input2);

        System.out.println("Min Depth (Example 1): " + obj.minDepth(root1)); // Expected: 2
        System.out.println("Min Depth (Example 2): " + obj.minDepth(root2)); // Expected: 5
    }
    
    // Method to implement
    public int minDepth(TreeNode root) {
        int arr[] = {0};
        parseTree(root, 1, arr, root);
        return arr[0];
    }
    
    static TreeNode parseTree(TreeNode root, int depth, int arr[], TreeNode parent) {
    	if (root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, depth+1, arr, root);
    	
    	if(root.right != null) parseTree(root.right, depth+1, arr, root);
    	
    	
    	if(depth < arr[0] && root != parent && (root.left == null && root.right == null)) arr[0] = depth;
    	return root;
    }
}
//sucessfull
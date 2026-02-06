package leetCode;

import java.util.*;

public class No938 {

    // Helper method to build tree from level-order input (nulls included)
    public static TreeNode buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode current = queue.poll();

            if (i < arr.length && arr[i] != null) {
                current.left = new TreeNode(arr[i]);
                queue.add(current.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                current.right = new TreeNode(arr[i]);
                queue.add(current.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {
    	No938 obj = new No938();

        Integer[] input1 = {10, 5, 15, 3, 7, null, 18};
        Integer[] input2 = {10, 5, 15, 3, 7, 13, 18, 1, null, 6};
        
        TreeNode root1 = buildTree(input1);
        TreeNode root2 = buildTree(input2);

        System.out.println("Range Sum 1: " + obj.rangeSumBST(root1, 7, 15)); // Expected: 32
        System.out.println("Range Sum 2: " + obj.rangeSumBST(root2, 6, 10)); // Expected: 23
    }
    
    // Method to be implemented
    public int rangeSumBST(TreeNode root, int low, int high) {
    	int sum[] = {0};
    	parseTree(root, low, high, sum);
    	return sum[0];
    }
    
    static TreeNode parseTree(TreeNode root, int low, int high, int sum[]) {
    	if (root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, low, high, sum);
    	
    	if(root.right != null) parseTree(root.right, low, high, sum);
    	
    	if(root.val <= high && root.val >= low) sum[0] += root.val;
    	
    	return root;
    }
}
//sucessfull
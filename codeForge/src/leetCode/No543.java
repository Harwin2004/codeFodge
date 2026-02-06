package leetCode;

import java.util.*;

public class No543 {

    // ---------------- Helper: Build Tree ----------------
    public static TreeNode buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode current = queue.poll();

            // Left child
            if (i < arr.length && arr[i] != null) {
                current.left = new TreeNode(arr[i]);
                queue.offer(current.left);
            }
            i++;

            // Right child
            if (i < arr.length && arr[i] != null) {
                current.right = new TreeNode(arr[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        No543 obj = new No543();

        // Example Input:
        // root = [1,2,3,4,5]
        Integer[] arr = {1, 2, 3, 4, 5};

        TreeNode root = buildTree(arr);

        // Call your function here
        int diameter = obj.diameterOfBinaryTree(root);

        System.out.println("Diameter of Binary Tree = " + diameter);
    }

    // Placeholder (Write your logic here)
    public int diameterOfBinaryTree(TreeNode root) {
    		int[] max = {0};
    		treeDepth(root, max, 0);
        return max[0];
    }
    
    public int treeDepth(TreeNode root, int[] max, int depth) {
    		if(root == null) return 0;
    		
    		int left = treeDepth(root.left, max, depth);
    		int right = treeDepth(root.right, max, depth);
    		
    		if(left + right > max[0])max[0] = left + right;
    		
    		
    		System.out.println(root.val + " -> " + right + " -- " + left + " => " + max[0]);
    		
    		return Math.max(left, right) + 1;
    		
    }
}

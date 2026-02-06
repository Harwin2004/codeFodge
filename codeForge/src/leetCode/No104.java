package leetCode;

import java.util.*;


public class No104 {

    // Helper to build binary tree from level-order array
    public static TreeNode buildTree(Integer[] values) {
        if (values.length == 0 || values[0] == null) return null;

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (!queue.isEmpty() && i < values.length) {
            TreeNode current = queue.poll();

            if (i < values.length && values[i] != null) {
                current.left = new TreeNode(values[i]);
                queue.offer(current.left);
            }
            i++;

            if (i < values.length && values[i] != null) {
                current.right = new TreeNode(values[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {
    	No104 tree = new No104();

        Integer[] input = {3, 9, 20, null, null, 15, 7};
        TreeNode root = buildTree(input);

        int depth = tree.maxDepth(root);
        System.out.println("Max Depth: " + depth);  // Expected: 3
    }
    
    // Method to calculate maximum depth
    public int maxDepth(TreeNode root) {
        int max[] = {Integer.MIN_VALUE};
        if (root == null) return 0;
        treeParsing(root, 1, max);
        return max[0];
    }
    
    static TreeNode treeParsing(TreeNode root, int depth, int max[]) {
    	if(root == null) return root;
    	
    	if(root.left != null) treeParsing(root.left, depth + 1, max);
    	
    	if(max[0] < depth) max[0] = depth;
    	
    	if(root.right != null) treeParsing(root.right, depth + 1, max);
    	
    	return root;
    }
}
//sucessfull

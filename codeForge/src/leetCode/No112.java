package leetCode;

import java.util.*;

public class No112 {

    // Helper to build a binary tree from level-order input
    public static TreeNode buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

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
    	No112 obj = new No112();

        Integer[] tree1 = {1,2,null,3,null,4,null,5};

        TreeNode root1 = buildTree(tree1);

        System.out.println(obj.hasPathSum(root1, 6)); // Expected: true
    }
    
    // Method to implement
    public boolean hasPathSum(TreeNode root, int targetSum) {
    	boolean arr[] = {false};
    	if(root.left == null & root.right == null) {
    		return root.val == targetSum;
    	}
    	parseTree(root, 0, arr, targetSum, root);
        return arr[0];
    }
    
    static TreeNode parseTree(TreeNode root, int sum, boolean flag[], int target, TreeNode parent) {
    	if(root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, sum + root.val, flag, target, root);
    	
    	
    	System.out.println("total value -> " + (sum + root.val));
    	System.out.println("target value -> " + target);
    	System.out.println("is target found -> " + (sum + root.val == target));
    	System.out.println("arr[0] -> " + flag[0]);
    	System.out.println("is not parent -> " + (root != parent));
    	System.out.println("hoverall condition -> " + (sum + root.val == target || flag[0] == true && root != parent));
    	System.out.println();
    	if((sum + root.val == target || flag[0] == true) && root != parent && (root.left == null & root.right == null)) {
    		flag[0] = true;
    		return root;
    	}
    	
    	if(root.right != null) parseTree(root.right, sum + root.val, flag, target, root);
    	
    	return root;
    }
}
//sucessfull
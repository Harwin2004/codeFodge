package leetCode;

import java.util.*;


public class No879 {

    // Helper method to build tree from level-order input (with nulls)
    public static TreeNode buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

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

    // Optional utility to print the right-skewed tree
    public static void printRightSkewed(TreeNode root) {
        while (root != null) {
            System.out.print(root.val + " ");
            root = root.right;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No879 obj = new No879();

        Integer[] input1 = {5, 3, 6, 2, 4, null, 8, 1, null, null, null, 7, 9};

        TreeNode root1 = buildTree(input1);

        TreeNode result1 = obj.increasingBST(root1);

        printRightSkewed(result1);  // Expected: 1 2 3 4 5 6 7 8 9  // Expected: 1 5 7
    }
    
    // Method to implement
    public TreeNode increasingBST(TreeNode root) {
        TreeNode top[] = {null};
        TreeNode prev[] = {null};
        parseTree(root, top, prev);
        return top[0];
    }
    
    static TreeNode parseTree(TreeNode root, TreeNode top[], TreeNode prev[]) {
    	if (root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, top, prev);
    	
    	if(top[0] == null) {
    		top[0] = root;
    		prev[0] = root;
    	}else {
    		prev[0].right = root;
        	root.left = null;
        	prev[0] = root;
    	}
    	
    	if(root.right != null) parseTree(root.right, top, prev);
    		
    	
    	return root;
    }
}
//sucessfull
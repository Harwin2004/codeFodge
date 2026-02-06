package leetCode;

import java.util.*;

public class No222 {
	
    // Helper method to build binary tree from level-order array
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

    public static void main(String[] args) {
    	No222 obj = new No222();

        Integer[] input = {1, 2, 3, 4, 5, 6};
        TreeNode root = buildTree(input);

        int result = obj.countNodes(root);
        System.out.println("Number of nodes: " + result);
    }
    
    // Method to implement
    public int countNodes(TreeNode root) {
        int count = 0;
        count = treeParsing(root, count);
        return count;
    }
    
    static int treeParsing(TreeNode root, int count) {
    	if(root == null) return count;
    	if(root.left != null) {
    		count = treeParsing(root.left, count);
    	}
    	count++;
    	if(root.right != null) {
    		count = treeParsing(root.right, count);
    	}
    	return count;
    }
}

//sucessfull


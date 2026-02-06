package leetCode;

import java.util.*;

public class No404 {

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
        No404 obj = new No404();

        Integer[] input1 = {3, 9, 20, null, null, 15, 7}; // Expected output: 24

        TreeNode root1 = buildTree(input1);

        System.out.println("Sum of left leaves (Tree 1): " + obj.sumOfLeftLeaves(root1));
    }
    
    // Method to implement
    public int sumOfLeftLeaves(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        
        parseLeftTree(root, list);
        
        return list.stream().reduce(0, (a,b) -> a+b);
    }
    
    static TreeNode parseLeftTree(TreeNode root, ArrayList<Integer> list) {
    	if(root == null) return root;
    	
    	if(root.left != null) {
    		if(root.left.left == null) {
    			System.out.println(root.left.val);
        		list.add(root.left.val);
    		}
    		parseLeftTree(root.left, list);
    	}
    	if(root.right != null) {
    		parseLeftTree(root.right, list);
    	}
    	
    	return root;
    }
}
//sucessfull
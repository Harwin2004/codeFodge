package leetCode;

import java.util.*;

public class No257 {

    // Helper to build binary tree from level-order array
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
    	No257 obj = new No257();

        Integer[] input = {1,2,3,null,5};
        TreeNode root = buildTree(input);

        List<String> paths = obj.binaryTreePaths(root);
        System.out.println("Binary Tree Paths: " + paths);
    }
    
    // Method to implement
    public List<String> binaryTreePaths(TreeNode root) {
    	ArrayList<String> list = new ArrayList<String>();
    	parsetree(root, new StringBuilder(), list);
    	System.out.println(list);
    	return list;
    }
    
    static TreeNode parsetree(TreeNode root, StringBuilder str, ArrayList<String> list) {
    	if(root == null) return root;
    	
    	str.append(root.val + "->");
    	if(root.left != null) parsetree(root.left, new StringBuilder(str), list);
    	
    	if(root.left == null && root.right == null) {
    		str.setLength(str.length() - 2);
    		list.add(str.toString());
    		return root;
    	}
    	
    	if(root.right != null) parsetree(root.right, new StringBuilder(str), list);
    	
    	return root;
    }
}
//sucessfull
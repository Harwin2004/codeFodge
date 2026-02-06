package leetCode;

import java.util.*;

public class No965 {

    // Helper to build tree from level-order input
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
    	No965 obj = new No965();

        Integer[] input1 = {1, 1, 1, 1, 1, null, 1}; // Expected: true
        Integer[] input2 = {2, 2, 2, 5, 2};          // Expected: false

        TreeNode root1 = buildTree(input1);
        TreeNode root2 = buildTree(input2);

        System.out.println("Tree 1 is univalued: " + obj.isUnivalTree(root1));
        System.out.println("Tree 2 is univalued: " + obj.isUnivalTree(root2));
    }
    
    // Method to implement
    public boolean isUnivalTree(TreeNode root) {
        int arr[] = {root.val};
        parseTree(root, arr);
        return arr[0] == root.val;
    }
    
    static TreeNode parseTree(TreeNode root, int arr[]) {
    	if(root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, arr);
    	
    	System.out.println("root value -> " + root.val);
    	System.out.println("default value -> " + arr[0]);
    	System.out.println(root.val != arr[0] );
    	System.out.println();
    	
    	if(root.val != arr[0] && arr[0] == 99999) return root;
    	else if(root.val != arr[0]) {
    		arr[0] = 99999;
    		return root;
    	}    	
    	
    	if(root.right != null) parseTree(root.right, arr);
    	
    	return root;
    }
}
//sucessfull
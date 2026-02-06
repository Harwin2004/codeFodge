package leetCode;

import java.util.*;

public class No1022 {

    // Helper: Build binary tree from level-order input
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
    	No1022 obj = new No1022();

        Integer[] input1 = {1, 0, 1, 0, 1, 0, 1}; // Expected: 22
        Integer[] input2 = {0};                  // Expected: 0

        TreeNode root1 = buildTree(input1);
        TreeNode root2 = buildTree(input2);

        System.out.println("Sum from root to leaves (Tree 1): " + obj.sumRootToLeaf(root1));
        System.out.println("Sum from root to leaves (Tree 2): " + obj.sumRootToLeaf(root2));
    }
    
    // Method to implement
    public int sumRootToLeaf(TreeNode root) {
    	int arr[] = new int[1]; 
        parseTree(root, "", arr);
        return arr[0];
    }
    
    static TreeNode parseTree(TreeNode root, String parentAddress, int arr[]) {
    	if(root == null) return root;
    	parentAddress += root.val;
    	if(root.left != null) parseTree(root.left, parentAddress, arr);
    	if(root.right != null) parseTree(root.right, parentAddress, arr);
    	
    	if(root.left == null && root.right == null) arr[0] += (Integer.parseInt(parentAddress,2));
    	return root;
    }
}
//sucessfull
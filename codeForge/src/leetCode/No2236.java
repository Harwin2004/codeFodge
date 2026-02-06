package leetCode;

import java.util.*;

public class No2236 {

    // Helper to build binary tree from level-order array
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
    	No2236 obj = new No2236();

        Integer[] input1 = {10, 4, 6}; // Expected: true
        Integer[] input2 = {5, 3, 1};  // Expected: false

        TreeNode root1 = buildTree(input1);
        TreeNode root2 = buildTree(input2);

        System.out.println("Check Tree 1: " + obj.checkTree(root1));
        System.out.println("Check Tree 2: " + obj.checkTree(root2));
    }
    
    // Method to implement
    public boolean checkTree(TreeNode root) {
        return root.right.val + root.left.val == root.val;
    }
}
//sucessfull
package leetCode;

import java.util.*;

public class No129 {

    // Helper: Convert array (with nulls) to binary tree
    public TreeNode arrayToTree(Integer[] arr) {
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
    	No129 obj = new No129();

        Integer[] arr = {4, 9, 0, 5, 1};
        TreeNode root = obj.arrayToTree(arr);

        int result = obj.sumNumbers(root);
        System.out.println(result);
    }
    

    public int sumNumbers(TreeNode root) {
        int sum[] = {0};
        parse(root, sum, 0);
        return sum[0];
    }
    
    static TreeNode parse (TreeNode root, int sum[] , int value) {
    	if(root == null) return root;
    	
    	
    	value = value* 10 + root.val;
    	
    	if(root.left != null) parse(root.left, sum, value);
    	
    	if(root.left == null && root.right == null) sum[0]+=value;
    	
    	if(root.right != null) parse(root.right, sum, value);
    	
    	return root;
    	
    }
}
//sucessfull
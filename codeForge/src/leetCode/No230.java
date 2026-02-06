package leetCode;

import java.util.*;

public class No230 {

    // Helper: Build binary tree from array (null for empty nodes)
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
        No230 obj = new No230();

        Integer[] input = {3, 1, 4, null, 2};
        int k = 1;

        TreeNode root = obj.arrayToTree(input);

        int result = obj.kthSmallest(root, k);
        System.out.println(result);
    }
    

    public int kthSmallest(TreeNode root, int k) {
        int count[] = {0,0};
        boolean flag[] = {false};
        parse(root, count, flag, k);
        return count[1];
    }
    
    static TreeNode parse(TreeNode root, int[] count, boolean[] flag, int k) {
    	if (root == null || flag[0]) return root;
    	
    	if(root.left != null) parse(root.left, count, flag, k);
    	
    	if(count[0]++ < k) {
    		count[1] = root.val;
    	}else {
    		flag[0] = true;
    		return root;
    	}
    	
    	if(root.right != null) parse(root.right, count, flag, k);
    	
    	return root;
    }
}

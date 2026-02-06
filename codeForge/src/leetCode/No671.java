package leetCode;

import java.util.*;

public class No671 {

    // Helper to build binary tree from level-order array
    public static TreeNode buildTree(Integer[] arr) {
        if (arr == null || arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int index = 1;

        while (!queue.isEmpty() && index < arr.length) {
            TreeNode node = queue.poll();

            if (index < arr.length && arr[index] != null) {
                node.left = new TreeNode(arr[index]);
                queue.offer(node.left);
            }
            index++;

            if (index < arr.length && arr[index] != null) {
                node.right = new TreeNode(arr[index]);
                queue.offer(node.right);
            }
            index++;
        }

        return root;
    }

    public static void main(String[] args) {
    	No671 obj = new No671();

        Integer[] input = {2,2,2};
        TreeNode root = buildTree(input);

        int result = obj.findSecondMinimumValue(root);
        System.out.println("Second minimum value: " + result);  // Expected: 5
    }
    
    // Method to be implemented
    public int findSecondMinimumValue(TreeNode root) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        parseTree(root, queue);
        queue.poll();
        
        return queue.isEmpty() ? -1 : queue.peek();
    }
    
    static TreeNode parseTree(TreeNode root, PriorityQueue<Integer> queue) {
    	if (root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, queue);
    	
    	System.out.println(root.val);
    	if(!queue.contains(root.val)) queue.add(root.val);
    	
    	if(root.right != null) parseTree(root.right, queue);
    	
    	return root;
    	
    }
}
//sucessfull
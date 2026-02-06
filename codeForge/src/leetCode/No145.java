package leetCode;

import java.util.*;

public class No145 {

    // Helper: Build binary tree from level-order array (nulls included)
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
    	No145 obj = new No145();

        Integer[] input1 = {1, null, 2, 3};
        Integer[] input2 = {1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9};
        Integer[] input3 = {};
        Integer[] input4 = {1};

        TreeNode root1 = buildTree(input1);
        TreeNode root2 = buildTree(input2);
        TreeNode root3 = buildTree(input3);
        TreeNode root4 = buildTree(input4);

        System.out.println("Output 1: " + obj.preorderTraversal(root1));
        System.out.println("Output 2: " + obj.preorderTraversal(root2));
        System.out.println("Output 3: " + obj.preorderTraversal(root3));
        System.out.println("Output 4: " + obj.preorderTraversal(root4));
    }
    
    // Method to implement
    public List<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        parseTree(root, list);
        //System.out.println(list);
        return list;
    }
    
    static TreeNode parseTree(TreeNode root, ArrayList<Integer> list) {
    	if (root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, list);
    	
    	if(root.right != null) parseTree(root.right, list);
    	
    	list.add(root.val);
    	
    	return root;
    }
}
//sucessfull
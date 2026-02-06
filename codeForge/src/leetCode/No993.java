package leetCode;

import java.util.*;

public class No993 {

    // Helper method to build a binary tree from level-order input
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
    	No993 obj = new No993();

        Integer[] input1 = {1,2,3,null,null,4,5};

        TreeNode root1 = buildTree(input1);

        System.out.println("Example 1: " + obj.isCousins(root1, 4, 5));
    }
    
    // Method to implement
    public boolean isCousins(TreeNode root, int x, int y) {
    	root.val = 9999999;
        ArrayList<Integer> list = new ArrayList<Integer>();
        int level = 1;
        int depth = 0;
        parseTree(root, list, level, depth);
        int rootIndex = list.indexOf(9999999);
        int indexOfX = list.indexOf(x);
        int indexOfY = list.indexOf(y);
        boolean condition1 = list.get(indexOfX+1) == list.get(indexOfY + 1);
        boolean condition2 = list.get(indexOfX + 2) == list.get(indexOfY + 2);
        boolean condition3 = indexOfX < rootIndex && indexOfY > rootIndex;
        boolean condition4 = indexOfY < rootIndex && indexOfX > rootIndex;
        System.out.println(list);
        System.out.println(indexOfX);
        System.out.println(indexOfY);
        System.out.println(list.get(indexOfX+1) + " == " + list.get(indexOfY + 1));
        System.out.println(list.get(indexOfX + 2) + " == " + list.get(indexOfY + 2));
        
        return  condition1 && condition2 && (condition3 || condition4) ;
        
    }
    
    static TreeNode parseTree(TreeNode root, ArrayList<Integer> list, int level, int depth) {
    	
    	if(root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, list, level+1, depth+=1);
    	
    	list.add(root.val);
    	list.add(level);
    	list.add(depth);
    	depth = level;
    	
    	if(root.right != null) parseTree(root.right, list, level+1, depth+=1);
    	
    	return root;
    }
}
//failed in close

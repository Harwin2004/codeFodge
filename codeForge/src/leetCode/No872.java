package leetCode;

import java.util.*;

public class No872 {

    // Helper to build tree from level-order array with nulls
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
    	No872 obj = new No872();

        Integer[] root1Arr = {3,5,1,6,2,9,8,null,null,7,4};
        Integer[] root2Arr = {3,5,1,6,7,4,2,null,null,null,null,null,null,9,8};

        TreeNode root1 = buildTree(root1Arr);
        TreeNode root2 = buildTree(root2Arr);

        System.out.println("Are trees leaf-similar? " + obj.leafSimilar(root1, root2));
    }
    
    // Method to implement
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> list1 = new ArrayList<Integer>();
        ArrayList<Integer> list2 = new ArrayList<Integer>();
        parseTree(root1, list1);
        parseTree(root2, list2);
        
        System.out.println(list1);
        System.out.println(list2);
        return list1.equals(list2);
    }
    
    static TreeNode parseTree(TreeNode root,ArrayList<Integer> list) {
    	if (root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, list);
    	
    	if(root.left == null && root.right == null) list.add(root.val);
    	
    	if(root.right != null) parseTree(root.right, list);
    	
    	return root;
    }
}
//sucessfull
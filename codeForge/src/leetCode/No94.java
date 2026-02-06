package leetCode;

import java.util.*;


public class No94 {

    

    // Helper method to print list
    public static void printList(List<Integer> list) {
        for (int val : list) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    // Manually create binary tree from example
    public static void main(String[] args) {
    	No94 obj = new No94();

        // Example 1: [1,null,2,3]
        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.left = new TreeNode(3);

        List<Integer> result = obj.inorderTraversal(root);
        System.out.print("Inorder Traversal: ");
        printList(result);
    }
    // Method to be implemented
    public List<Integer> inorderTraversal(TreeNode root) {
    	
    	ArrayList<Integer> list = new ArrayList<Integer>();
    	
    	return travesal(root, list);
    }
    
    public static ArrayList<Integer> travesal(TreeNode root, ArrayList<Integer> list){
    	if(root == null){
            return list;
        }
    	System.out.println(root.val);
    	if(root.left != null) {
    		travesal(root.left, list);
    	}
		list.add(root.val);
		if(root.right != null) {
    		travesal(root.right, list);
    	}
    	
    	return list;
    }
}


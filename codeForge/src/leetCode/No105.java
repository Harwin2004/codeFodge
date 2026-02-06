package leetCode;

import java.util.*;

public class No105 {

    // Helper: Convert array to binary tree (for testing output only)
    public TreeNode arrayToTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode current = queue.poll();

            if (i < arr.length && arr[i] != null) {
                current.left = new TreeNode(arr[i]);
                queue.add(current.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                current.right = new TreeNode(arr[i]);
                queue.add(current.right);
            }
            i++;
        }
        return root;
    }

    // Helper: Print tree in level order
    public void printTree(TreeNode root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<String> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                result.add("null");
                continue;
            }
            result.add(String.valueOf(node.val));
            queue.add(node.left);
            queue.add(node.right);
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
    	No105 obj = new No105();

        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};

        TreeNode root = obj.buildTree(preorder, inorder);
        obj.printTree(root);
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
    	TreeNode root = null;
    	for(int a : preorder) {
    		TreeNode node = new TreeNode(a);
    		if(root == null) {
    			root = node;
    			continue;
    		}
    		parse(root, node);
    	}
        return root;
    }
    
    static TreeNode parse(TreeNode root, TreeNode node) {
    	if(root == null) return root;
    	
    	if(node.val > root.val) {
    		if(root.right != null) parse(root.right, node);
    		else root.right = node;
    	}
    	
    	if(node.val < root.val) {
    		if(root.left != null) parse(root.left, node);
    		else root.left = node;
    	}
    	
    	return root;
    }
}
//failed
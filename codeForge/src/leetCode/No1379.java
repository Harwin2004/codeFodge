package leetCode;

import java.util.*;

public class No1379 {

    // Helper to build a binary tree from level-order array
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

    // Helper: Find a reference to a node with given value in the tree
    public static TreeNode findNode(TreeNode root, int val) {
        if (root == null) return null;
        if (root.val == val) return root;
        TreeNode left = findNode(root.left, val);
        if (left != null) return left;
        return findNode(root.right, val);
    }

    public static void main(String[] args) {
    	No1379 obj = new No1379();

        Integer[] treeArr = {7, 4, 3, null, null, 6, 19};
        TreeNode original = buildTree(treeArr);
        TreeNode cloned = buildTree(treeArr);

        TreeNode target = findNode(original, 3);

        TreeNode result = obj.getTargetCopy(original, cloned, target);
        if (result != null) System.out.println("Found target copy in cloned tree: " + result.val);
        else System.out.println("Target not found.");
    }
    
    // Method to implement
    public final TreeNode getTargetCopy(TreeNode original, TreeNode cloned, TreeNode target) {
    	TreeNode tar[] = new TreeNode[1];
        TreeNode root = parseTree(cloned, target,tar);
        return tar[0].val == target.val ? tar[0] : null;
    }
    static TreeNode parseTree(TreeNode root, TreeNode target,TreeNode tar[]) {
    	if(root == null) return root;
    	if(root.val == target.val) {
    		tar[0] = root;
    		return root;
    	}
    	
//    	System.out.println("left node of " + root.val + " => " + root.left != null);
//    	System.out.println("right node of " + root.val + " => " + root.right != null);
    	
    	if(root.left != null)  parseTree(root.left, target, tar);
    	if(root.right != null)  parseTree(root.right, target, tar);
    	
    	return root;
    }
}
//sucessfull
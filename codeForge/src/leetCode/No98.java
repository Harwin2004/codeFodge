package leetCode;

import java.util.*;

public class No98 {

    // Helper: Convert array to binary tree (level order)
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
        No98 obj = new No98();

        Integer[] input = {5,1,4,null,null,3,6};
        TreeNode root = obj.arrayToTree(input);

        obj.printTree(root);

        boolean result = obj.isValidBST(root);
        System.out.println("Is Valid BST? " + result);
    }
    

    public boolean isValidBST(TreeNode root) {
    	boolean[] flag = {true};
    	Integer prev[] = {null};
        parsing(root, flag,prev);
        if(root.left == null && root.right == null) return true;
        return flag[0];
    }
    
    static TreeNode parsing(TreeNode root, boolean flag[], Integer prev[]) {
    	if (root == null || !flag[0]) return root;
    	
    	if(root.left != null) parsing(root.left, flag, prev);
    	
        if(prev[0] == null) prev[0] = root.val;
    	else if(prev[0] >= root.val) {
    		flag[0] = false;
    		return root;
    	}
    	prev[0] = root.val;
    	
    	if(root.right != null) parsing(root.right, flag, prev);
    	
    	return root;
    }
}
//sucessfull
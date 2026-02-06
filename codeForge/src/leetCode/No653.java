package leetCode;

import java.util.*;

public class No653 {

    // Helper method to build tree from level-order array
    public static TreeNode buildTree(Integer[] arr) {
        if (arr == null || arr.length == 0 || arr[0] == null) return null;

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
    	No653 obj = new No653();

        Integer[] input = {5, 3, 6, 2, 4, null, 7};
        TreeNode root = buildTree(input);

        int k = 9;
        boolean result = obj.findTarget(root, k);
        System.out.println("Target found: " + result);  // Expected: true
    }
    
    // Method to be implemented
    public boolean findTarget(TreeNode root, int k) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        parseTree(root, list);
        System.out.println(list);
        
        
        for(int i=0 ; i<list.size() ; i++) {
        	for(int j=i+1 ; j<list.size() ; j++) {
        		if(list.get(i) + list.get(j) == k) {
        			return true;
        		}
        	}
        }
        return false;
    }
    
    static TreeNode parseTree(TreeNode root, ArrayList<Integer> list) {
    	if (root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, list);

    	list.add(root.val);
    	
    	if(root.right != null) parseTree(root.right, list);
    	
    	return root;
    }
}
//sucessfull
package leetCode;

import java.util.*;

public class No572 {

    // Helper to build binary tree from level-order array
    public static TreeNode buildTree(Integer[] values) {
        if (values == null || values.length == 0 || values[0] == null) return null;

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (!queue.isEmpty() && i < values.length) {
            TreeNode current = queue.poll();

            if (i < values.length && values[i] != null) {
                current.left = new TreeNode(values[i]);
                queue.offer(current.left);
            }
            i++;

            if (i < values.length && values[i] != null) {
                current.right = new TreeNode(values[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {
    	No572 checker = new No572();

        Integer[] rootArr = {1,1};
        Integer[] subRootArr = {1};

        TreeNode root = buildTree(rootArr);
        TreeNode subRoot = buildTree(subRootArr);

        boolean result = checker.isSubtree(root, subRoot);
        System.out.println("Is Subtree: " + result);  // Expected: true
    }
    
    // Method to be implemented
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        boolean flag[] = {false};
        searchRoot(root, subRoot, flag);
        return flag[0];
    }
    static TreeNode searchRoot(TreeNode root, TreeNode subTree, boolean flag[]) {
    	if (root == null) return root;
    	
    	if(root.left != null) searchRoot(root.left, subTree, flag);
    	
    	if(root.right != null) searchRoot(root.right, subTree, flag);
    	
    	if(root.val == subTree.val && flag[0] == false) {
    		ArrayList<Integer> list1 = new ArrayList<Integer>();
    		ArrayList<Integer> list2 = new ArrayList<Integer>();
    		treeParsing(root,list1);
    		treeParsing(subTree, list2);
    		System.out.println(list1);
    		System.out.println(list2);
    		System.out.println(list1.equals(list2));
    		System.out.println();
    		flag[0] = list1.equals(list2);
    		if (flag[0]) return root;
    	}
    	return root;
    }
    static TreeNode treeParsing(TreeNode root, ArrayList<Integer> list) {
    	if (root == null) return root;
    	
    	list.add(root.val);

    	if(root.left != null) treeParsing(root.left, list);
    	
    	
    	if(root.right != null) treeParsing(root.right, list);
    	
    	return root;
    }
}


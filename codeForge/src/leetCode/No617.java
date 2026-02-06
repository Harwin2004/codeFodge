package leetCode;

import java.util.*;

public class No617 {

    // Convert level-order array (with nulls) into a binary tree
    public static TreeNode buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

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

    // Print binary tree level-order
    public static void printLevelOrder(TreeNode root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        List<String> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node != null) {
                result.add(String.valueOf(node.val));
                queue.offer(node.left);
                queue.offer(node.right);
            } else {
                result.add("null");
            }
        }

        // Trim trailing nulls
        int last = result.size() - 1;
        while (last >= 0 && result.get(last).equals("null")) {
            last--;
        }

        System.out.println(result.subList(0, last + 1));
    }

    public static void main(String[] args) {
    	No617 sol = new No617();

        Integer[] input1 = {1, 3, 2, 5};
        Integer[] input2 = {2, 1, 3, null, 4, null, 7};

        TreeNode root1 = buildTree(input1);
        TreeNode root2 = buildTree(input2);

        TreeNode merged = sol.mergeTrees(root1, root2);

        printLevelOrder(merged);
    }
    
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> list1 = new ArrayList<Integer>();
        ArrayList<Integer> list2 = new ArrayList<Integer>();
        
        treeParsing(root1, list1);
        treeParsing(root2, list2);
        
        System.out.println(list1);
        System.out.println(list2);
        
        return null;
    }
    
    static TreeNode treeParsing(TreeNode root, ArrayList<Integer> list) {
    	if(root == null) return root;
    	
    	list.add(root.val);
    	if(root.left != null) treeParsing(root.left, list);
    	else list.add(null);
    	
    	if(root.right != null) treeParsing(root.right, list);
    	else list.add(null);
    	
    	return root;
    }
}

//failed
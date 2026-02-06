package leetCode;

import java.util.*;

public class No101 {



    // Helper to build binary tree from level-order array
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

    // Optional: Helper to print tree in level-order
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

        // Remove trailing nulls
        int last = result.size() - 1;
        while (last >= 0 && result.get(last).equals("null")) {
            last--;
        }

        System.out.println(result.subList(0, last + 1));
    }

    public static void main(String[] args) {
    	No101 obj = new No101();

        Integer[] input1 = {1,2,2,2,null,2}; // true

        TreeNode root1 = buildTree(input1);

        System.out.println("Tree is symmetric: " + obj.isSymmetric(root1));
    }
    
    // Method to implement
    public boolean isSymmetric(TreeNode root) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        
        parsetreeLeft(root.left, list1);
        parsetreeRight(root.right, list2);
        
        System.out.println(list1);
        System.out.println(list2);
        
        return list1.equals(list2);
    }
    
    static TreeNode parsetreeLeft(TreeNode root, ArrayList<Integer> list) {
    	if(root == null) return root;
    	
    	list.add(root.val);
    	
    	if(root.left != null) {
    		parsetreeLeft(root.left, list);
    	}else {
    		list.add(null);
    	}
    	
    	
    	if(root.right != null) {
    		parsetreeLeft(root.right, list);
    	}else {
    		list.add(null);
    	}
    	
    	return root;
    }
    
    static TreeNode parsetreeRight(TreeNode root, ArrayList<Integer> list) {
    	if(root == null) return root;
    	
    	list.add(root.val);

    	if(root.right != null) {
    		parsetreeRight(root.right, list);
    	}else {
    		list.add(null);
    	}
    	
    	
    	if(root.left != null) {
    		parsetreeRight(root.left, list);
    	}else {
    		list.add(null);
    	}
    	
    	return root;
    }
}
//sucessfull
package leetCode;

import java.util.*;

public class No226 {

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

    // Helper to print level-order output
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
    	No226 obj = new No226();

        Integer[] input = {4, 2, 7, 1, 3, 6, 9};
        TreeNode root = buildTree(input);

        TreeNode inverted = obj.invertTree(root);

        System.out.print("Inverted Tree (Level Order): ");
        printLevelOrder(inverted);
    }
    
    // Method to implement
    public TreeNode invertTree(TreeNode root) {
    	
        return treeParing(root);
    }
    
    static TreeNode treeParing(TreeNode root) {
    	if(root == null) return root;
    	
    	if(root.left != null) {
    		treeParing(root.left);
    	}
    	if(root.right != null) {
    		treeParing(root.right);
    	}
    	
    	TreeNode temp = root.left;
    	root.left = root.right;
    	root.right = temp;
    	
    	return root;
    	
    }
}
//sucessfull
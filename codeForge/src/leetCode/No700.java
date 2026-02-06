package leetCode;

import java.util.*;

public class No700 {

    // Helper to build tree from level-order array
    public static TreeNode buildTree(Integer[] arr) {
        if (arr == null || arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int idx = 1;

        while (!queue.isEmpty() && idx < arr.length) {
            TreeNode current = queue.poll();

            if (idx < arr.length && arr[idx] != null) {
                current.left = new TreeNode(arr[idx]);
                queue.offer(current.left);
            }
            idx++;

            if (idx < arr.length && arr[idx] != null) {
                current.right = new TreeNode(arr[idx]);
                queue.offer(current.right);
            }
            idx++;
        }

        return root;
    }

    // Helper to print tree in level-order for debugging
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
            if (node == null) {
                result.add("null");
                continue;
            }
            result.add(String.valueOf(node.val));
            queue.offer(node.left);
            queue.offer(node.right);
        }

        // Remove trailing nulls
        int i = result.size() - 1;
        while (i >= 0 && result.get(i).equals("null")) {
            result.remove(i);
            i--;
        }

        System.out.println(result);
    }

    public static void main(String[] args) {
        No700 obj = new No700();

        Integer[] input = {4, 2, 7, 1, 3};
        int val = 2;

        TreeNode root = buildTree(input);
        TreeNode result = obj.searchBST(root, val);
        printLevelOrder(result);  // Expected: [2, 1, 3]
    }
    
    // Method to be implemented
    public TreeNode searchBST(TreeNode root, int val) {
    	if(root.val > val && root.left != null) return searchBST(root.left, val);
    	else if(root.val < val && root.right != null) return searchBST(root.right, val);
    	else if(root.val == val) return root;
    	return null;
    }
    
}
//sucessfull
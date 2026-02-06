package leetCode;

import java.util.*;

public class No501 {

    // Helper to build a binary tree from level-order array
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
    	No501 obj = new No501();

        Integer[] input1 = {1,1};  // Expected output: [2]

        TreeNode root1 = buildTree(input1);

        System.out.println("Modes in Tree 1: " + Arrays.toString(obj.findMode(root1)));
    }
    
    // Method to implement
    public int[] findMode(TreeNode root) {
    	HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
    	
    	parseTree(root, map);
    	System.out.println(map);
    	Integer max = map.entrySet().stream().map((e) -> e.getValue()).max((x,y) -> Integer.compare(x, y)).get();    	
    	return map.entrySet().stream().filter((e) -> e.getValue() == max).map((e) -> e.getKey()).mapToInt(Integer :: intValue).toArray();
    }
    
    static TreeNode parseTree(TreeNode root, HashMap<Integer, Integer> map) {
    	if(root == null) return root;
    	
    	if(root.left != null) parseTree(root.left, map);
    	
    	
    	if(root.right != null) parseTree(root.right, map);
    	
    	int count = 1;
    	if(map.containsKey(root.val)) count+= map.get(root.val);
    	map.put(root.val, count);
    	
    	return root;
    }
}
//sucessfull
package leetCode;

import java.util.*;

public class No637 {

    // Helper to build binary tree from level-order input
    public static TreeNode buildTree(Integer[] values) {
        if (values == null || values.length == 0 || values[0] == null) return null;

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (i < values.length) {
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
    	No637 obj = new No637();

        Integer[] input = {3,9,20,null,null,15,7};
        TreeNode root = buildTree(input);

        List<Double> averages = obj.averageOfLevels(root);
        System.out.println("Averages of levels: " + averages);  // Expected: [3.0, 14.5, 11.0]
    }
    
    // Method to be implemented
    public List<Double> averageOfLevels(TreeNode root) {
        HashMap<Integer, Double> map = new HashMap<Integer, Double>();
        ArrayList<Integer> list = new ArrayList<Integer>();
        parseTree(root, map, 1, list);
        Double arr[] = new Double[map.size()];
        System.out.println(map);
        System.out.println(list);
        int index = 0;
        for(Map.Entry<Integer, Double> entry : map.entrySet()) {
        	System.out.println("value -> " + entry.getValue());
        	System.out.println("key -> " + entry.getKey());
        	System.out.println("count -> " + list.get(entry.getKey()-1));
        	arr[index] = entry.getValue() / list.get(entry.getKey()-1);
        	System.out.println("average -> " + arr[index++]);
        	System.out.println();
        }
        System.out.println(Arrays.toString(arr));
        
        return Arrays.asList(arr);
    }
    
    static TreeNode parseTree(TreeNode root, HashMap<Integer, Double> map, int depth, ArrayList<Integer> list) {
    	if (root == null) return root;
    	
    	if(list.size()< depth) {
    		list.add(1);
    	}else {
    		int count = list.get(depth-1);
    		list.set(depth-1, ++count);
    	}
    	
    	if(root.left != null) parseTree(root.left, map, depth + 1, list);
    	
    	double value = root.val;
    	if(map.containsKey(depth)) value+=map.get(depth);
    	map.put(depth, value);
    	
    	
    	
    	if(root.right != null) parseTree(root.right, map, depth + 1, list);
    	
    	return root;
    }
}
//sucessfull
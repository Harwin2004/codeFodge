package leetCode;

import java.lang.reflect.Array;
import java.util.*;
import java.util.Map.Entry;

public class No1123 {

    // ---------------- Helper: Build Tree ----------------
    public static TreeNode buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode current = queue.poll();

            // Left child
            if (i < arr.length && arr[i] != null) {
                current.left = new TreeNode(arr[i]);
                queue.offer(current.left);
            }
            i++;

            // Right child
            if (i < arr.length && arr[i] != null) {
                current.right = new TreeNode(arr[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        No1123 obj = new No1123();

        // Example Input:
        Integer[] arr = {1,3,2,14,10,4,6,null,null,null,11,8,5,9,7,null,null,15,null,16,13,null,null,12};

        TreeNode root = buildTree(arr);

        // Call your function here
        TreeNode ans = obj.lcaDeepestLeaves(root);

        System.out.println("Lowest Common Ancestor = " + ans.val);
    }

    // Placeholder (Write your logic)
    public TreeNode lcaDeepestLeaves(TreeNode root) {
    		ArrayList<TreeNode> list = new ArrayList<TreeNode>();
    		HashMap<TreeNode, TreeNode> map = new HashMap<TreeNode, TreeNode>();
    		int[] maxDepth = {0};
    		parsing(root, list, 1,maxDepth, map);
    		//list.forEach((node) -> System.out.print(node.val + " -> "));
    		if(list.size() == 1) return map.get(list.get(0));
    		else findCommonParrent(list, map);
    		for(Map.Entry<TreeNode, TreeNode> m : map.entrySet()) {
    			System.out.println(m.getKey().val + " -> " + m.getValue().val);
    		}
    		//System.out.println("Final answer => " + list.get(0).val);
        return list.get(0);
    }
    
    public void parsing(TreeNode root, ArrayList<TreeNode> list, int depth,int[] maxDepth, HashMap<TreeNode, TreeNode> map) {
    		if(root == null) return;
    		
    		if(root.left != null) {
    			map.put(root.left, root);
    			parsing(root.left, list, depth+1,maxDepth, map);
    		}
    		//System.out.println(root.val + " -> " + depth+ ","+ maxDepth[0] + " -> " + (maxDepth[0] < depth));
    		if(maxDepth[0] < depth) {
    			list.clear();
    			maxDepth[0] = depth;
    		}
    		if(maxDepth[0] == depth) list.add(root);
    		
    		if(root.right != null) {
    			map.put(root.right, root);
    			parsing(root.right, list, depth+1, maxDepth, map);
    		}
    		
    		return;
    }
    
    public TreeNode findCommonParrent(ArrayList<TreeNode> list, HashMap<TreeNode, TreeNode> map) {
    	
    	Set<TreeNode> set = new HashSet<>(list);

	while (set.size() > 1) {
	    Set<TreeNode> next = new HashSet<>();
	    for (TreeNode node : set) {
	        next.add(map.get(node));
	    }
	    set = next;
	}
	return set.iterator().next();
    		
    }
}

package leetCode;

import java.util.*;

public class No113 {

    // Helper: Convert array (with nulls) to binary tree
    public TreeNode arrayToTree(Integer[] arr) {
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

    // Helper: Print list of lists
    public void printPaths(List<List<Integer>> paths) {
        for (List<Integer> path : paths) {
            System.out.println(path);
        }
    }

    public static void main(String[] args) {
    	No113 obj = new No113();

        Integer[] arr = {5,4,8,11,null,13,4,7,2,null,null,5,1};
        int targetSum = 22;

        TreeNode root = obj.arrayToTree(arr);

        List<List<Integer>> result = obj.pathSum(root, targetSum);
        obj.printPaths(result);
    }
    

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
//    	ArrayList<List<Integer>> list = new ArrayList<List<Integer>>();
//    	if(root.left == null & root.right == null & root.val == targetSum) {
//    		list.add(Arrays.asList(root.val));
//    		System.out.println(list);
//    		return list;
//    	}
//    	parseTree(root, 0, targetSum, root, new ArrayList<Integer>(), list);
        return null;
    }
    
    static TreeNode parseTree(TreeNode root, int sum, int target, TreeNode parent, ArrayList<Integer> list, ArrayList<List<Integer>> result) {
    	if(root == null) return root;
    	
    	
    	list.add(root.val);
    	sum+=root.val;
    	ArrayList<Integer> newList = new ArrayList<Integer>(list);
    	
    	
    	if(root.left != null) parseTree(root.left, sum, target, root, newList,result);
    	
//    	System.out.print(list + " -> ");
//    	System.out.println(list.stream().reduce(0, (a,b)-> a+b) + " == " + (sum + root.val));
    	
    	
    	if(sum == target && root != parent && (root.left == null && root.right == null)) {
    		result.add(list);
    		return root;
    	}
    	
    	if(root.right != null) parseTree(root.right, sum, target, root,newList, result);
    	
    	return root;
    }
    
    
}

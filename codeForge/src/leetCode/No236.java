package leetCode;

import java.util.*;

public class No236 {

    // Helper method to build binary tree from array
    public TreeNode arrayToTree(Integer[] arr) {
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

    // Helper method to find a node by value (assuming unique values)
    public TreeNode findNode(TreeNode root, int val) {
        if (root == null) return null;
        if (root.val == val) return root;
        TreeNode left = findNode(root.left, val);
        return (left != null) ? left : findNode(root.right, val);
    }

    public static void main(String[] args) {
        No236 obj = new No236();

        Integer[] tree = {3,5,1,6,2,0,8,null,null,7,4};
        TreeNode root = obj.arrayToTree(tree);

        TreeNode p = obj.findNode(root, 5);
        TreeNode q = obj.findNode(root, 4);

        TreeNode lca = obj.lowestCommonAncestor(root, p, q);
        System.out.println(lca != null ? lca.val : "null");
    }
    

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    	
    	Object[] arr = new Object[] {null, null};
    	
    	parse(root, p, new boolean[]{false}, new ArrayList<>(), arr, 0);
    	parse(root, q, new boolean[]{false}, new ArrayList<>(), arr, 1);
    	
    	
    	ArrayList<TreeNode> l1 = (ArrayList<TreeNode>) arr[0];
    	ArrayList<TreeNode> l2 = (ArrayList<TreeNode>) arr[1];
    	TreeNode prev = null;
    	int i=0;
//    	
//    	l1.forEach((a)-> System.out.print(a.val + " - "));
//    	System.out.println();
//    	l2.forEach((a)-> System.out.print(a.val + " - "));
//    	System.out.println();
    	
    	
    	while(i<l1.size() && i<l2.size()) {
    		System.out.println(l1.get(i).val + " ---- " + l2.get(i).val + " -> " + (l1.get(i) == l1.get(i)));
    		if(l1.get(i) == l2.get(i)) prev = l1.get(i);
    		else break;
    		i++;
    	}
        return prev;
    }
    
    static TreeNode parse(TreeNode root, TreeNode target,boolean[] flag, ArrayList<TreeNode> list, Object arr[], int index) {
    	if(root == null || flag[0]) return root;
    	
    	list.add(root);
    	if(root.left != null) parse(root.left, target, flag, new ArrayList<TreeNode>(list), arr, index);
    	
    	if(root == target) {
    		
    		arr[index] = list;
    		flag[0] = true;
    		return root;
    	}
    	
    	if(root.right != null) parse(root.right, target, flag, new ArrayList<TreeNode>(list), arr, index);
    	
    	return root;
    }
}

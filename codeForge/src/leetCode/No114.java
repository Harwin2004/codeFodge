package leetCode;

import java.util.*;

public class No114 {

    // Utility method to build tree from level-order input (null represented as Integer.MIN_VALUE)
    public static TreeNode buildTree(Integer[] nodes) {
        if (nodes.length == 0 || nodes[0] == null) return null;

        TreeNode root = new TreeNode(nodes[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (i < nodes.length) {
            TreeNode current = queue.poll();

            if (i < nodes.length && nodes[i] != null) {
                current.left = new TreeNode(nodes[i]);
                queue.offer(current.left);
            }
            i++;

            if (i < nodes.length && nodes[i] != null) {
                current.right = new TreeNode(nodes[i]);
                queue.offer(current.right);
            }
            i++;
        }
        return root;
    }

    // Utility method to print the tree as a flattened linked list
    public static void printFlattened(TreeNode root) {
        while (root != null) {
            System.out.print(root.val);
            if (root.right != null) System.out.print(" -> ");
            root = root.right;
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	No114 obj = new No114();

        // Modify this array for custom tree input
        Integer[] input = {1, 2, 5, 3, 4, null, 6};
        TreeNode root = buildTree(input);

        obj.flatten(root);
        printFlattened(root);
    }
    

    public void flatten(TreeNode root) {
    	if(root == null) return;
        ArrayList<TreeNode> list = new ArrayList<>();
        parseTree(root, list);
        //Collections.sort(list, (x, y)-> Integer.compare(x.val, y.val));
        for(int i=0 ; i<list.size()-1 ; i++) {
        	TreeNode r = list.get(i);
        	r.left = null;
        	r.right = list.get(i+1);
        }
        list.get(list.size()-1).right = null;
    }
    
    static TreeNode parseTree(TreeNode root, ArrayList<TreeNode> list) {
    	if(root == null) return root;
    	
    	list.add(root);
    	if(root.left != null) parseTree(root.left, list);
    	
    	if(root.right != null) parseTree(root.right, list);
    	
    	return root;
    }
}
//sucessfull
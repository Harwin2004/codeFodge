package leetCode;

import java.util.*;

public class No103 {

    // Helper: Convert array to binary tree (level order)
    public TreeNode arrayToTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode current = queue.poll();
            if (i < arr.length && arr[i] != null) {
                current.left = new TreeNode(arr[i]);
                queue.add(current.left);
            }
            i++;
            if (i < arr.length && arr[i] != null) {
                current.right = new TreeNode(arr[i]);
                queue.add(current.right);
            }
            i++;
        }
        return root;
    }

    // Helper: Print tree in level order
    public void printTree(TreeNode root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<String> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                result.add("null");
                continue;
            }
            result.add(String.valueOf(node.val));
            queue.add(node.left);
            queue.add(node.right);
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
    	No103 obj = new No103();

        Integer[] input = {3, 9, 20, null, null, 15, 7}; // [[3],[20,9],[15,7]]
        TreeNode root = obj.arrayToTree(input);

        obj.printTree(root);

        List<List<Integer>> result = obj.zigzagLevelOrder(root);
        System.out.println(result);
    }
    

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
    	if(root == null) return new ArrayList<List<Integer>>();
    	
        List<List<Integer>> res = new ArrayList<List<Integer>>(); 
        Deque<TreeNode> queue = new ArrayDeque<>();
        
        queue.offer(root);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(root.val);
        int i=1;
        int j = 0;
        int size = 1;
        
        while(!queue.isEmpty()) {
        	TreeNode main = queue.poll();
        	i--;
        	if(i<0) i=0;
        	if(i==0) {
        		if(size % 2 == 0) res.add(list.reversed());
        		else res.add(list);
        		size++;
        		list = new ArrayList<Integer>();
        		i = j;
        		j = 0;
        	}
        	
        	if(main.left != null) {
        		queue.offer(main.left);
        		list.add(main.left.val);
        		j++;
        		
        	}
        	if(main.right != null){
        		queue.offer(main.right);
        		list.add(main.right.val);
        		j++;
        	}
        }
        return res;
    }
}
//sucessfull
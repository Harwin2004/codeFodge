package leetCode;

import java.util.*;

public class No199 {

    // Helper: Build binary tree from array (null for empty nodes)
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

    public static void main(String[] args) {
        No199 obj = new No199();

        Integer[] input = {1, 2, 3, null, 5, null, 4};
        TreeNode root = obj.arrayToTree(input);

        List<Integer> result = obj.rightSideView(root);
        System.out.println(result);
    }
    

    public List<Integer> rightSideView(TreeNode root) {
        ArrayDeque<TreeNode> queue = new ArrayDeque<TreeNode>();
        ArrayList<Integer> list = new ArrayList<Integer>();

        queue.offer(root);
        
        int i=1;
        int j=0;
        int last = root.val;
        
        while(!queue.isEmpty()) {
        	TreeNode current = queue.poll();
        	i--;
        	if(i<0) i=0;
        	
        	if(i==0) {
        		i=j;
        		j=0;
        		list.add(last);
        		
        	}
        	if(current.left !=null) {
        		last = current.left.val;
        		queue.offer(current.left);
        		j++;
        	}
        	if(current.right != null) {
        		last = current.right.val;
        		queue.offer(current.right);
        		j++;
        	}
        	

        }
        return list;
    }
}
//sucessfull
package leetCode;

import java.util.*;

public class No337 {

    // Helper method to build binary tree from array input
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

    public static void main(String[] args) {
        No337 obj = new No337();
        Integer[] tree = {4,1,null,2,null,3};
        TreeNode root = obj.arrayToTree(tree);

        int result = obj.rob(root);
        System.out.println(result);
    }
    

    public int rob(TreeNode root) {
        ArrayDeque<TreeNode> queue = new ArrayDeque<TreeNode>();
        int even = 0;
        int odd = 0;
        boolean flag = true;
        int sum = root.val;
        
        queue.offer(root);
        
        int i=1;
        int j=0;
        
        while(!queue.isEmpty()) {
        	root = queue.poll();
        	i--;
        	if(i<0) i=0;
        	if(i==0) {
        		i=j;
        		j=0;
        		
        		if(flag) even +=sum;
        		else odd += sum;
        		flag = !flag;
        		sum=0;
        	}
        	
        	if(root.left != null) {
        		queue.offer(root.left);
        		sum+=root.left.val;
        		j++;
        	}
        	if(root.right != null) {
        		queue.offer(root.right);
        		sum+=root.right.val;
        		j++;
        	}
        }
        return Math.max(even, odd);
    }
}
//failed
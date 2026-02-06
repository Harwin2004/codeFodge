package leetCode;

import java.util.ArrayList;
import java.util.List;

import java.util.*;



public class No100 {

    // Helper to build a binary tree from a level-order Integer array
    public static TreeNode buildTree(Integer[] arr) {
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
        No100 obj = new No100();

        // Example 1
        Integer[] pArr = {1,null,2,3};
        Integer[] qArr = {1,null,2,null,3};

        TreeNode p = buildTree(pArr);
        TreeNode q = buildTree(qArr);
        
        boolean result = obj.isSameTree(p, q);
        System.out.println("Trees are the same: " + result);
    }
    // Placeholder for the solution
    public boolean isSameTree(TreeNode p, TreeNode q) {
    	
    	List<TreeNode> list1 = LeverOrderTraversal(p);
    	List<TreeNode> list2 = LeverOrderTraversal(q);
    	
//    	System.out.println(list1);
//    	System.out.println(list2);
    	
    	if(list1.size() != list2.size()) {
    		return false;
    	}
    	
    	for(int i=0 ; i<list1.size() ; i++) {
    		if(list1.get(i) ==null || list2.get(i) ==null) {
    			//System.out.println(list1.get(i) + " == " + list2.get(i) + " ---> " + !(list1.get(i) == list2.get(i)));
    			if(!(list1.get(i) == list2.get(i))) {
    				return false;
    			}
    			continue;
    		}
    		//System.out.println(list1.get(i).val + " == " + list2.get(i).val + " ---> " + !(list1.get(i).val == list2.get(i).val));
    		if(!(list1.get(i).val == list2.get(i).val)) {
    			return false;
    		}
    		
    	}
    	return true;
    	
    }
    
    public static ArrayList<TreeNode> LeverOrderTraversal(TreeNode p){
    	ArrayList<TreeNode> list = new ArrayList<TreeNode>();
    	
    	if(p == null) {
    		return list;
    	}
    	list.add(p);
    	
    	int t1 = 1;
    	int t2 = 0;
    	int index = 0;
    	
    	while(!(t1 == 0 && t2 == 0 || index == list.size())) {
    		TreeNode node= list.get(index);
    		
    		if(node != null) {
    			//Left Node
        		if(node.left != null) {
        			list.add(node.left);
        			t2++;
        		}else {
        			list.add(null);
        			t1++;
        		}
        		//Right Node
        		if(node.right != null) {
        			list.add(node.right);
        			t2++;
        		}else {
        			list.add(null);
        			t1++;
        		}
        		
        		t1--;
        		
        		if(t1 == 0) {
        			t1 = t2;
        			t2 = 0;
        		}
        		//System.out.println(node.val + " ---- " + t1 + " == " + t2 + "    Index = >" + index + " -> " + node.val);
        		//System.out.println(list);
    		}
    		index++;
    		
    	}
    	return list;
    }
}

//sucessfull
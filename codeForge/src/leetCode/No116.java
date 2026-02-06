package leetCode;

import java.util.*;

public class No116 {
	
	public static  class Node {
	    public int val;
	    public Node left;
	    public Node right;
	    public Node next;

	    public Node() {}

	    public Node(int val) {
	        this.val = val;
	    }

	    public Node(int val, Node left, Node right, Node next) {
	        this.val = val;
	        this.left = left;
	        this.right = right;
	        this.next = next;
	    }
	}
	
		
    // Utility to build perfect binary tree from level-order input
    public static Node buildTree(Integer[] nodes) {
        if (nodes.length == 0 || nodes[0] == null) return null;

        Node root = new Node(nodes[0]);
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (i < nodes.length) {
            Node current = queue.poll();

            if (i < nodes.length && nodes[i] != null) {
                current.left = new Node(nodes[i]);
                queue.offer(current.left);
            }
            i++;

            if (i < nodes.length && nodes[i] != null) {
                current.right = new Node(nodes[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    // Utility to print tree level by level using next pointers
    public static void printLevels(Node root) {
        Node levelStart = root;
        while (levelStart != null) {
            Node current = levelStart;
            levelStart = null;
            while (current != null) {
                System.out.print(current.val + " ");
                if (levelStart == null) {
                    if (current.left != null) levelStart = current.left;
                    else if (current.right != null) levelStart = current.right;
                }
                current = current.next;
            }
            System.out.println("#");
        }
    }

    public static void main(String[] args) {
    	No116 obj = new No116();

        Integer[] input = {1, 2, 3, 4, 5, 6, 7};
        Node root = buildTree(input);

        root = obj.connect(root);
        printLevels(root);
    }
    

    public Node connect(Node root) {
    	ArrayList<Node> list = levelOrderTraversal(root);
    	int i=0;
    	int j = 0;
    	int level = 0;

    	while(i<list.size()-1) {
    		j += Math.pow(2, level);
    		while(i < j && i<list.size()-1) {
    			System.out.println(level + " -> " + list.get(i).val);
    			
    			if(i<j-1) list.get(i).next = list.get(i+1);
    	
    			i++;
    		}
    		level++;
    	}
        return root;
    }
    
    static ArrayList<Node> levelOrderTraversal(Node root){
    	ArrayList<Node> list = new ArrayList<Node>();
    	list.add(root);
    	int i = 0;
    	int j = 1;
    	while(i != j) {
    		Node r = list.get(i);
    		if(r.left != null) {
    			list.add(r.left);
    			j++;
    		}
    		if(r.right != null) {
    			list.add(r.right);
    			j++;
    		}
    		i++;
    	}
    	return list;
    }
}
//sucessfull
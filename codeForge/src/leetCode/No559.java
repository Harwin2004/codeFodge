package leetCode;

import java.util.*;

public class No559 {

    // ---------------- Helper: Build N-ary Tree ----------------
    public static Node buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;

        Node root = new Node(arr[0]);
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        int i = 2; // children start after first null

        while (!queue.isEmpty() && i < arr.length) {
            Node parent = queue.poll();

            // ✅ Initialize children list if null
            if (parent.children == null) {
                parent.children = new ArrayList<>();
            }

            // Add children until null separator
            while (i < arr.length && arr[i] != null) {
                Node child = new Node(arr[i]);

                parent.children.add(child);
                queue.offer(child);

                i++;
            }

            i++; // skip null separator
        }

        return root;
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        No559 obj = new No559();

        // Example Input:
        // root = [1,null,3,2,4,null,5,6]
        Integer[] arr = {1, null, 3, 2, 4, null, 5, 6};

        Node root = buildTree(arr);

        // Call your function here
        int depth = obj.maxDepth(root);

        System.out.println("Maximum Depth of N-ary Tree = " + depth);
    }

    // Placeholder (Write your logic here)
    public int maxDepth(Node root) {
    		int[] max = {0};
    		parse(root, max, 1);
        return max[0];
    }
    
    public void parse(Node root, int[] max, int depth) {
	    	if(root == null) return;
	    	
	    	if(max[0] < depth) max[0] = depth;
	    	
	    	if(root.children != null && !root.children.isEmpty()) {
	    		for(Node node : root.children) {
	    			parse(node, max, depth+1);
	    		}
	    	}
    }
}

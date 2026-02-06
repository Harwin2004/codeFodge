package leetCode;

import java.util.*;

public class No138 {
	
	static class Node {
	    int val;
	    Node next;
	    Node random;

	    public Node(int val) {
	        this.val = val;
	        this.next = null;
	        this.random = null;
	    }
	}

    // Helper to build list from array of [val, random_index] format
    public static Node buildList(int[][] arr) {
        if (arr.length == 0) return null;

        List<Node> nodeList = new ArrayList<>();
        for (int[] item : arr) {
            nodeList.add(new Node(item[0]));
        }

        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length - 1)
                nodeList.get(i).next = nodeList.get(i + 1);

            Integer randIdx = arr[i][1];
            if (randIdx >= 0 && randIdx < arr.length) {
                nodeList.get(i).random = nodeList.get(randIdx);
            }
        }

        return nodeList.get(0);
    }

    // Helper to print the list in [val, random_val] format
    public static void printList(Node head) {
        Map<Node, Integer> nodeIndex = new HashMap<>();
        List<Node> nodes = new ArrayList<>();
        Node curr = head;
        int idx = 0;
        while (curr != null) {
            nodeIndex.put(curr, idx++);
            nodes.add(curr);
            curr = curr.next;
        }

        curr = head;
        while (curr != null) {
            int val = curr.val;
            String randStr = curr.random == null ? "null" : String.valueOf(nodeIndex.get(curr.random));
            System.out.println("[" + val + ", " + randStr + "]");
            curr = curr.next;
        }
    }

    public static void main(String[] args) {
        int[][] input = {
            {7, -1}, {13, 0}, {11, 4}, {10, 2}, {1, 0}
        };

        Node head = buildList(input);
        No138 obj = new No138();
        Node copiedHead = obj.copyRandomList(head);

        System.out.println("Original List:");
        printList(head);
        System.out.println("Copied List:");
        printList(copiedHead);
    }
    

    public Node copyRandomList(Node head) {
    	HashMap<Node, Node> cloneMap = new HashMap<Node, Node>();
    	//HashMap<Node, Node> randomMap = new HashMap<Node, Node>();
    	Node first = new Node(head.val);
    	Node current = head.next;
    	Node prev = first;
    	cloneMap.put(head, first);
    	//randomMap.put(head, head.random);
    	while(current != null) {
    		Node node = new Node(current.val);
    		prev.next = node;
    		cloneMap.put(current, node);
        	//randomMap.put(current, current.random);
    		prev = node;
    		current = current.next;
    	}
//    	for(Map.Entry<Node, Node> entry : cloneMap.entrySet()) {
//    		System.out.print(entry.getKey().val + " -> ");
//    		System.out.println(entry.getValue().val);
//    	}
//    	System.out.println();
//    	System.out.println();
//    	
    	Node current1 = head;
    	Node current2 = first;
    	
    	while(current1 != null && current2 != null) {
    		current2.random = cloneMap.get(current1.random);
    		current1 = current1.next;
    		current2 = current2.next;
    	}
        return first;
    }
}
//sucessfull
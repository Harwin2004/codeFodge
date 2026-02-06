package linkedList;

import linkedList.DoublyLinkedList.Node;

public class CircularDoublyLinkedList {
	class Node{
		int data;
		Node next;
		Node prev;
		
		Node(int data){
			this.data = data;
		}
	}
	
	private Node head;
	private Node tail;
	private int size;
	
	public int size() {
		return size;
	}
	
	public Node head() {
		return head;
	}
	
	public Node tail() {
		return tail;
	}
	
	public int getFirst() {
		return head.data;
	}
	
	public int getLast(){
		return tail.data;
	}
	
	public boolean isEmpty() {
		return head==null && tail==null;
	}
	
	public String toString() {
		String output = "[";
		Node current = head;
		for(int i=0 ; i<size ; i++) {
			if(size-1 == i) {
				output +=current.data + "]";
			}else {
				output += current.data + ", ";
			}
			current = current.next;
		}
		return output;
	}
	
	public boolean equals(CircularDoublyLinkedList sl) {
		return this.toString().equals(sl.toString());
	}
	
	public void display() {
		Node current = head;
		for(int i=0 ; i<(2*size) ; i++) {
			if(size-1 == i) {
				System.out.println(current.data);
			}else {
				System.out.print(current.data + " -> ");
			}
			current = current.next;
		}
	}
	
	public void valueOf(int index) {
		if(index < 0) {
			throw new IndexOutOfBoundsException("Index value cannot be negative");
		}else if(index >= size){
			throw new IndexOutOfBoundsException("Index value doesn't exist");
		}else {
			Node current = head;
			for(int i=0 ; i<=index ; i++) {
				if(index == i) {
					System.out.println(current.data);
				}
				current = current.next;
			}
		}
	}
	
	public void append(int data) {
		Node node = new Node(data);
		if(isEmpty()) {
			head = node;
			tail = node;
		}else {
			tail.next = node;
			node.next = head;
			node.prev = tail;
			head.prev = node;
			tail = node;
		}
		size++;
	}
	
	public void prepend(int data) {
		Node node= new Node(data);
		if(isEmpty()) {
			head = node;
			tail = node;
		}else {
			node.next = head;
			node.prev = tail;
			head.prev = node;
			tail.next = node;
			head = node;
		}
		size++;
	}
	
	public void insert(int index, int data) {
		if(index < 0){
			throw new IndexOutOfBoundsException("Index value cannot be negative");
		}else if(index == 0) {
			prepend(data);
		}else if(index > size){
			append(data);
		}else {
			Node node = new Node(data);
			Node current = head;
			for(int i=0 ; i<size ; i++) {
				if(index-1== i) {
					current.next.prev = node; 
					node.next = current.next;
					current.next = node;
					node.prev = current;
					
				}
				current = current.next;
			}
			size++;
		}
	}
	
	public void removeFirst() {
		if(size ==1) {
			head = tail = null;
		}else {
			head = head.next;
			head.prev = tail;
			tail.next = head;
		}
		size--;
	}
	
	public void removeLast() {
		if(!isEmpty()) {
			tail = tail.prev;
			tail.next.prev = head;
			head.prev = tail;
			size--;
		}
	}
	
	public void delete(int index) {		
		if(index < 0) {
			throw new IndexOutOfBoundsException("Index value cannot be negative");
		}else if(index == 0) {
			removeFirst();
		}else {
			Node current = head;
			for(int i=0 ; i<size-1 ; i++) {
				if(index-1 == i) {
					current.next = current.next.next;
					current.next.prev = current;
				}
				current = current.next;
			}
			size--;
		}
	}
	
	public void middle() {
		Node t1 = head;
		Node t2 = head;
		for(int i=0 ; i<size/2 ; i++) {
			t1 = t1.next;
			t2 = t2.next.next;
			if(t2 == tail) {
				System.out.println(t1.data);
				System.exit(1);
			}else if (t2.next == tail) {
				System.out.println(t1.data + " " + t1.next.data);
				System.exit(1);
			}
		}
	}
	
	public void merge(CircularDoublyLinkedList sl) {		
		this.tail.next = sl.head;
		this.size+= sl.size;
	}
	
	public int indexOf(int data) {
		Node current = head;
		if(!isEmpty()) {
			for(int i=0 ; i<size ; i++) {
				if(current.data == data) {
					return i;
				}
				current = current.next;
			}
		}
		return -1;
	}
	
	public void reverse() {
		Node current = head;
		tail = head;
		for(int i=0 ; i<size ; i++) {
			Node temp = current.next;
			current.next = current.prev;
			current.prev = temp;
			
			head = current;
			current = current.prev;
		}
	}
	
	
	
}

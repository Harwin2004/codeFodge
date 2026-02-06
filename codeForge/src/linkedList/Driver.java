package linkedList;

public class Driver {
	public static void main(String[] args) {
		CircularDoublyLinkedList dl = new CircularDoublyLinkedList();
		dl.append(5);
		dl.append(10);
		dl.append(15);
		dl.append(20);
		dl.append(25);
		dl.append(30);
		
		dl.display();
		dl.reverse();
		System.out.println("\n\n");
		dl.display();
		System.out.println("\n\n");
		System.out.println(dl.head().data);
		System.out.println(dl.tail().data);
		
	}
}

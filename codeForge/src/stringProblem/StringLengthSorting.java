package stringProblem;

import java.util.Comparator;
import java.util.PriorityQueue;

public class StringLengthSorting {
	public static void main(String[] args) {
		
		Name[] names = {
				new Name("a"),
				new Name("ab"),
				new Name("abc"),
				new Name("abcd"),
				new Name("abcde"),
				new Name("abcdef")
		};
		
		
		LengthComparator lc = new LengthComparator();
		PriorityQueue<Name> queue= new PriorityQueue<Name>(lc);
		
		
		for(Name s: names) {
		queue.offer(s);
		}
		

		for(int i=0 ; i<names.length ; i++) {
			System.out.println(queue.peek().name.length() + " => " + queue.poll());
		}
		
	}
}

class LengthComparator implements Comparator<Name>{

	@Override
	public int compare(Name o1, Name o2) {
		
		return Integer.compare(o1.name.length(), o2.name.length());
	}
}

class Name{
	String name;
	
	Name(String name){
		this.name = name;
	}

	@Override
	public String toString() {
		return "Name [name=" + name + "]";
	}
}
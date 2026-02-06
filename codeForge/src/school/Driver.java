package school;

import java.util.Arrays;

public class Driver {
	public static void main(String[] args) {
		Students[] student = {
				new Students("Alice", 101, new int[]{85, 90, 78}),
		        new Students("Bob", 102, new int[]{70, 88, 92}),
		        new Students("Charlie", 103, new int[]{95, 89, 84}),
		        new Students("Diana", 104, new int[]{60, 75, 80}),
		        new Students("Ethan", 105, new int[]{99, 100, 98})
		};
		
		AverageComparator ac = new AverageComparator();
		Arrays.sort(student, ac);
		
		System.out.println(student[0] + " => " + student[0].average());
	}
}

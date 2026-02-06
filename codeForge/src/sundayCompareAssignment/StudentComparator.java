package sundayCompareAssignment;

import java.util.Arrays;
import java.util.Comparator;

public class StudentComparator {
	public static void main(String[] args) {
		Students[] students = {
				new Students("Arjun", 211422245101L, new int[] {85, 90, 88, 92, 87}),
				new Students("Bhavana", 211422245112L, new int[] {78, 82, 91, 85, 89}),
				new Students("Chirag", 211422245134L, new int[] {69, 74, 80, 77, 70}),
				new Students("Deepa", 211422245158L, new int[] {92, 88, 95, 94, 90}),
				new Students("Eshan", 211422245199L, new int[] {76, 85, 79, 81, 83})
		};
		
		System.out.println("\n\t sorting with Agerage of marks \t\n");
		StudentAverageComparator sac = new StudentAverageComparator();
		Arrays.sort(students, sac);
		for(Students s: students) {
			System.out.println(s);
		}
		
	}
}

class Students{
	String name;
	long rollNo;
	int marks[] = new int[5];
	double average;
	
	Students(String name, long rollNo, int[] marks) {
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
		
		int sum = 0;
		for(int a: marks) {
			sum+=a;
		}
		average = sum/marks.length;
	}
	
	@Override
	public String toString() {
	    return "Student [ Name=" + name + ", RollNo=" + rollNo + ", Marks=" + Arrays.toString(marks) + ",Average=" + average + " ]";
	}

}

class StudentAverageComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Students s1 = (Students) o1;
		Students s2 = (Students) o2;
		return Double.compare(s1.average, s2.average);
	}
}

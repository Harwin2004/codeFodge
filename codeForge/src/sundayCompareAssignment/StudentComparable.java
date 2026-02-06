package sundayCompareAssignment;

import java.util.Arrays;

public class StudentComparable {
	public static void main(String[] args) {
		Student student[] = {
				new Student("Arvind", 20, 211422245123L),
				new Student("Meena", 19, 211422245187L),
				new Student("Rahul", 22, 211422245199L),
				new Student("Priya", 21, 211422245145L),
				new Student("John", 18, 211422245108L),
		};
		
		Arrays.sort(student);
		System.out.println(Arrays.toString(student));
	}
}

class Student implements Comparable{
	String name;
	int age;
	long rollNo;
	
	Student(String name, int age, long rollNo){
		this.name = name;
		this.age = age;
		this.rollNo = rollNo;
	}

	@Override
	public int compareTo(Object o) {
		Student s = (Student) o;
		return (int)(this.rollNo - s.rollNo);
	}
	
	public String toString() {
        return "Student [ name='" + name + "', age=" + age + ", rollNo=" + rollNo + " ] ";
    }
	
}
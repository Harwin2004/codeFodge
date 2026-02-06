package students;

public class studentsDriver {
	public static void main(String[] args) {
		String name = "Harwin";
		int[] marks = {67,45,9,33,90};
		StudentsDetail d = new StudentsDetail(name, marks);
		
		System.out.println("Average marks of the student : " + StudentUtility.calculateAverage(d));
		System.out.println("The student have passed in all subject? : " + StudentUtility.isPassed(d));
		System.out.println("Status of the students \n" + StudentUtility.getStudentsDetails(d));
	}
}

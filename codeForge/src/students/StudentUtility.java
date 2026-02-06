package students;

public class StudentUtility {
	static int sum = 0;
	static double average = 0;
	public static double calculateAverage(StudentsDetail s) {
		
		
		for(int i=0 ; i<s.getMarks().length ; i++) {
			sum += s.getMarks()[i];
		}
		average = sum / s.getMarks().length;
		
		return average;
	}
	
	public static boolean isPassed(StudentsDetail s) {
		for(int i=0 ; i<s.getMarks().length ; i++) {
			if(s.getMarks()[i]<= 35) {
				return false;
			}
		}
		return true;
	}
	
	public static String getStudentsDetails(StudentsDetail s) {

		String name = "Name : " + s.getName();
		String averageMarks = average + "";
		String passOrFail = isPassed(s) ? " passed in all subject" : " fail in some subjects";
		String details = "The name of the studen is " + name + " with the average score of " +averageMarks + passOrFail;
		
		return details;
	}
}

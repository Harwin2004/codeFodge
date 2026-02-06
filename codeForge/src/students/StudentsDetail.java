package students;

public class StudentsDetail {
	private String name;
	private int[] marks = new int[5];
	
	StudentsDetail(String name,int[] marks) {
		setName(name);
		setMarks(marks);
	}
	
	void setName(String name){
		this.name = name;
	}
	
	String getName() {
		return name;
	}
	
	void setMarks(int[] marks) {
		this.marks = marks;
	}
	
	int[] getMarks() {
		return marks;
	}
}

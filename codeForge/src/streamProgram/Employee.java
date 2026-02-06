package streamProgram;

public class Employee {
	int id;
	String name;
	int age;
	int yeadOfJoined;
	String cityName;
	String department;
	Double salary;
	
	public Employee(int id, String name, int age, int yeadOfJoined, String cityName, String department, Double salary) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.yeadOfJoined = yeadOfJoined;
		this.cityName = cityName;
		this.department = department;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", yeadOfJoined=" + yeadOfJoined
				+ ", cityName=" + cityName + ", department=" + department + ", salary=" + salary + "]\n";
	}
	
	
}

package sundayCompareAssignment;

import java.util.Arrays;
import java.util.Comparator;

public class EmployeeBothCompare {
	public static void main(String[] args) {
		Employee employee[] = {
				new Employee("Alice", 101, 55000.0),
				new Employee("Bob", 102, 62000.5),
				new Employee("Charlie", 103, 47000.75),
				new Employee("David", 104, 72000.25),
				new Employee("Eve", 105, 50000.0)
		};
		
		System.out.println("\n\t Sorting with id(Normal sorting) \t\n");
		Arrays.sort(employee);
		for(Employee e: employee) {
			System.out.println(e);
		}
		
		System.out.println("\n\t Sorting with length of the name(Custom sorting) \t\n");
		EmployeeNameLengthComparator enlc = new EmployeeNameLengthComparator();
		Arrays.sort(employee,enlc);
		for(Employee e: employee) {
			System.out.println(e);
		}
		
		System.out.println("\n\t Sorting with salary(Custom sorting) \t\n");
		EmployeeSalaryComparator esc = new EmployeeSalaryComparator();
		Arrays.sort(employee,esc);
		for(Employee e: employee) {
			System.out.println(e);
		}
	}
}
class Employee implements Comparable{
	
	String name;
	int id;
	double salary;
	
	Employee(String name, int id, double salary){
		this.name = name;
		this.id = id;
		this.salary = salary;
	}

	@Override
	public int compareTo(Object o) {
		Employee e = (Employee) o;
		return this.id - e.id;
	}
	
	@Override
	public String toString() {
	    return "Employee [ Name=" + name + ", ID=" + id + ", Salary=" + salary + " ]";
	}
}

class EmployeeSalaryComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Employee e1 = (Employee) o1;
		Employee e2 = (Employee) o2;
		return Double.compare(e1.salary, e2.salary);
	}
}


class EmployeeNameLengthComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Employee e1 = (Employee) o1;
		Employee e2 = (Employee) o2;
		return Integer.compare(e1.name.length(), e2.name.length());
	}
	
}
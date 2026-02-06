package streamProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Driver {
	public static void main(String[] args) {
		List<Employee> list = Arrays.asList(
				new Employee(1, "Alice", 28, 2015, "New York", "HR", 55000.0),
				new Employee(2, "Bob", 32, 2012, "Los Angeles", "Finance", 72000.0),
				new Employee(3, "Charlie", 26, 2018, "Chicago", "IT", 60000.0),
				new Employee(4, "Diana", 30, 2014, "Houston", "Marketing", 65000.0),
				new Employee(5, "Ethan", 45, 2010, "Phoenix", "Sales", 80000.0),
				new Employee(6, "Fiona", 29, 2016, "Philadelphia", "IT", 62000.0),
				new Employee(7, "George", 35, 2013, "San Antonio", "HR", 58000.0),
				new Employee(8, "Hannah", 27, 2019, "San Diego", "Finance", 67000.0),
				new Employee(9, "Ian", 31, 2011, "Dallas", "Operations", 70000.0),
				new Employee(10, "Julia", 33, 2017, "San Jose", "IT", 69000.0)
				);
		
		
		//System.out.println(list.stream().filter((obj)->obj.age > 30).map((obj) -> obj.name).toList());
		
		//System.out.println(list.stream().filter((obj) -> obj.yeadOfJoined > 2015).map((obj) -> obj.name).toList());
		
		//System.out.println(list.stream().filter((obj) -> obj.department == "IT").map((obj) -> obj.name).toList());
		
		//System.out.println(list.stream().filter((obj) -> obj.salary > 65000).map((obj) -> obj.name).toList());
		
		//System.out.println(list.stream().sorted((x,y) -> Integer.compare(x.age, y.age)).toList());
		
		//System.out.println(list.stream().sorted((x,y) -> Double.compare(x.salary, y.salary)).toList());
			
		//System.out.println(list.stream().sorted((x,y) -> x.name.compareTo(y.name)).toList()); // wrong
		
//		list.stream()
//	    .sorted(Comparator.comparing(Employee::YeadOfJoined)
//	                      .thenComparing(Employee::getName))
//	    .forEach(e -> System.out.println(e.getName() + " - " + e.getYeadOfJoined()));

		
		
	}
}

//Employee employees[] = {
//		new Employee(1, "Alice", 28, 2015, "New York", "HR", 55000.0),
//		new Employee(2, "Bob", 32, 2012, "Los Angeles", "Finance", 72000.0),
//		new Employee(3, "Charlie", 26, 2018, "Chicago", "IT", 60000.0),
//		new Employee(4, "Diana", 30, 2014, "Houston", "Marketing", 65000.0),
//		new Employee(5, "Ethan", 45, 2010, "Phoenix", "Sales", 80000.0),
//		new Employee(6, "Fiona", 29, 2016, "Philadelphia", "IT", 62000.0),
//		new Employee(7, "George", 35, 2013, "San Antonio", "HR", 58000.0),
//		new Employee(8, "Hannah", 27, 2019, "San Diego", "Finance", 67000.0),
//		new Employee(9, "Ian", 31, 2011, "Dallas", "Operations", 70000.0),
//		new Employee(10, "Julia", 33, 2017, "San Jose", "IT", 69000.0),
//};
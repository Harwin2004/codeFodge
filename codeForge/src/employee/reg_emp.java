package employee;

public class reg_emp extends employee1 {
    private double salary;
    reg_emp(int id,String name,double salary)
    {
        super(id,name);
        setSalary(salary);
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    void displayDetails()
    {
        System.out.println("regular employee :"+getName());
        System.out.println("ID : "+getId());
        System.out.println("salary: "+getSalary());
    }


    
}

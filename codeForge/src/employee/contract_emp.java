package employee;

public class contract_emp extends employee1{
    private double payper_hour;
    contract_emp(int id,String name,double payper_hour)
    {
        super(id,name);
        setPayper_hour(payper_hour);


    }
    public double getPayper_hour() {
        return payper_hour;
    }
    public void setPayper_hour(double payper_hour) {
        this.payper_hour = payper_hour;
    }
    void displayDetails()
    {
        System.out.println("contract employee :"+getName());
        System.out.println("ID : "+getId());
        System.out.println("salary: "+getPayper_hour());
    }
    
}

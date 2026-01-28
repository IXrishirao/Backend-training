    import java.util.*;
    public class Employee {
    int id;
    String name;
    int monthlysalary;
    static String companyname="Innovatechs Technology Solutions";
    public Employee(int id,String name,int monthlysalary){
        this.id=id;
        this.name=name;
        this.monthlysalary=monthlysalary;
    }
    public void displayEmployeedetails(){
        System.out.println(id);
        System.out.println(name);
        System.out.println(monthlysalary);
        System.out.println(companyname);
    }
    public int calculateAnnualSalary(){
        return 12*monthlysalary;
    }
    public static void main(String args[]){
        Employee e1=new Employee(100,"Sai",1100);
        Employee e2=new Employee(101,"Vijay",1000);
        e1.displayEmployeedetails();
        System.out.println("");
        e2.displayEmployeedetails();
        System.out.println("Annual salary of "+e1.name);
        System.out.println(e1.calculateAnnualSalary());
        System.out.println("Annual salary of "+e1.name);
        System.out.println(e2.calculateAnnualSalary());
    }
}
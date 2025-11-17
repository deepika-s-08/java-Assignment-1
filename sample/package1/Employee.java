package package1;
public class Employee {
    public String name;
    protected double salary;
    String department;
    private int id;

    public Employee(String name,double salary,String department,int id){
        this.name=name;
        this.salary=salary;
        this.department=department;
        this.id=id;
    }

    public void showDetails(){
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
        System.out.println("Department: "+department);
    }
}

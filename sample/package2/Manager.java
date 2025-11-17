package package2;
import package1.Employee;

public class Manager extends Employee {

    public Manager(String name,double salary,String department,int id){
        super(name,salary,department,id);
    }

    public void display(){
        System.out.println("Manager Name: "+name);
        System.out.println("Salary: "+salary);
    }

    public static void main(String[] args){
        Manager m=new Manager("Mani",75000,"IT",101);
        m.display();
    }
}

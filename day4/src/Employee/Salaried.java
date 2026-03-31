package Employee;
import java.util.*;
public class Salaried{
    public String emp_name, emp_id, ad , dn;
    public int age;
    public double exp,sal;
    Scanner sc = new Scanner(System.in);
    public void getData(){
        System.out.println("enter the employee details:");
        System.out.println("name:");
        this.emp_name=sc.next();
        System.out.println("id:");
        this.emp_id=sc.next();
        System.out.println("address:");
        this.ad=sc.next();
        System.out.println("department name:");
        this.dn=sc.next();
        System.out.println("age:");
        this.age=sc.nextInt();
        System.out.println("sal:");
        this.sal=sc.nextDouble();
    }
    public void printData(){
        System.out.println("enter the employee details:");
        System.out.println("name:"+this.emp_name);
        
        System.out.println("id:"+this.emp_id);
        System.out.println("address:"+this.ad);
        System.out.println("department name:"+this.dn);
        System.out.println("age:"+this.age);
        System.out.println("sal:"+this.sal);
        System.out.println("years of expreience:"+this.exp);
    }
}
import java.util.*;

class Emp{
    String name;
    int age;
    double sal;

    static double c=0.0,tS=0.0,tA=0.0;

    Emp(String n,int age,double sal){
        this.name=n;
        this.age=age;
        this.sal=sal;
        c++;
        tS+=sal;
        tA+=age;
    }

    void display(){
        System.out.println(name+"   "+age+"   "+sal+"   ");
    }

    static void avg(){
        System.out.println(tS/c+"   "+tA/c);
    }

}

public class Code4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   
        String x;
        int a;
        double s;
        Emp arr[]= new Emp[n];
        for(int i=0;i<n;i++){
            System.out.println("details of "+i);
            x=sc.next();
            a=sc.nextInt();
            s=sc.nextDouble();
            arr[i]=new Emp(x,a,s);
        }
        for(int i=0;i<n;i++){
            arr[i].display();
        }
        Emp.avg();
        sc.close();
    }
}
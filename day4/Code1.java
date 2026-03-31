import java.util.*;

interface dep{
    String depName="DS",depHead="MR. DUTTA";

    void getDetails();
    void printDetails();
}

class Hostel{
    String hn,hl;
    int nor;

    Scanner sc = new Scanner(System.in);
    void getDetailsH(){
        hn = sc.next();
        hl = sc.next();
        nor = sc.nextInt();    
    }

    void printDetailsH(){
        // Hostel h = new Hostel(hn,hl,nor);
        System.out.println(hn);
        System.out.println(hl);
        System.out.println(nor);
    }
}

class Student extends Hostel implements dep{
    String n;
    String es;
    String regNo;
    double avgM;
    public void getDetails(){
        n=sc.next();
        es=sc.next();
        regNo=sc.next();
        avgM=sc.nextDouble();
        getDetailsH();
    }
    public void printDetails(){
        System.out.println(n);
        System.out.println(es);
        System.out.println(regNo);
        System.out.println(avgM);
        System.out.println(depHead);
        System.out.println(depName);
        printDetailsH();
    }
}

public class Code1{
    public static void main(String[] args){
        Student s = new Student();
        s.getDetails();
        s.printDetails();
    }
}
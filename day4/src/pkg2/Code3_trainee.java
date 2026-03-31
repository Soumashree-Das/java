package pkg2;
import Employee.Salaried;
import java.util.*;
import java.time.*;
class Trainee extends Salaried {
    String train_dom;
    int day,month,year;
    LocalDate doj ;
    LocalDate today = LocalDate.now();
    double score;
    Scanner sc = new Scanner(System.in);
    @Override
    public void getData(){
        super.getData();
        System.out.println("training domain:");
        this.train_dom=sc.next();
        System.out.println("date of joining:");
        System.out.println("day:");
        this.day=sc.nextInt();
        System.out.println("month:");
        this.month=sc.nextInt();
        System.out.println("year:");
        this.year=sc.nextInt();
        System.out.println("training score:");
        this.score=sc.nextDouble();

        doj = LocalDate.of(year,month,day);
        exp = today.getYear() - doj.getYear();

        if(today.getMonthValue()<doj.getMonthValue() || (today.getMonthValue()==doj.getMonthValue() && (today.getDayOfMonth()<doj.getDayOfMonth()))){
            exp--;
        }
    }

    @Override
    public void printData(){
        super.printData();
        System.out.println("training domain:"+this.train_dom);
        System.out.println("training score:"+this.score);
        System.out.println("training date of joining:"+this.doj);
    }

    Boolean isEligible(){
        if(exp>=1 && score>=80){
            return true;
        }
        return false;
    }

    
}
public class Code3_trainee{
    public static void main(String[] args){
        Trainee t = new Trainee();
        t.getData();
        t.printData();
        if(t.isEligible()){
            System.out.println("eligible!");
        }else{
            System.out.println("not eligible!");
        }
    }
}

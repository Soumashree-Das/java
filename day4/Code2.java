
import java.util.Scanner;

interface Calculator {

    double add(double a, double b);

    double multiply(double a, double b);

    double subtract(double a, double b);
}

interface Circle {

    double area(double radius);

    double circumference(double radius);
}

abstract class Sample {

    abstract void print();
}

class Demo extends Sample implements Calculator, Circle {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        if (a > b) {
            return a - b; 
        }else {
            return b - a;
        }
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double area(double radius) {
        return 4 * Math.PI * radius * radius;
    }

    public double circumference(double radius) {
        return 2 * Math.PI * radius;
    }

    void print() {
        System.out.println("this is the print method!");
    }
}

public class Code2 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        double a, b;
        Demo d = new Demo();
        while (true) {
            System.out.println("what do you want to calculate?");
            System.out.println("enter 1. for addition:-");
            System.out.println("enter 2. for substraction:-");
            System.out.println("enter 3. for multiplication:-");
            System.out.println("enter 4. for area and circumference calculation of  a circle:-");
            System.out.println("enter 0 to end!");
            int choice = sc.nextInt();
            switch (choice) {
                case 0:
                    return ;
                case 1:
                    System.out.println("enter two numbers to add:-");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println(d.add(a, b));
                    break;
                case 2:
                    System.out.println("enter two numbers to add:-");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println(d.subtract(a, b));
                    break;
                case 3:
                    System.out.println("enter two numbers to add:-");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println(d.multiply(a, b));
                    break;
                case 4:
                    System.out.println("enter radius of a circle:-");
                    a = sc.nextDouble();
                    System.out.println("area:" + d.area(a) + " circumference:" + d.circumference(a));
                    break;
                default:
                    System.out.println("No operations selected!");
            }
        }
    }
}

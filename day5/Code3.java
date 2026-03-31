import java.util.Scanner;

class TooHot extends Exception {
    TooHot(String msg) {
        super(msg);
    }
}

class TooCold extends Exception {
    TooCold(String msg) {
        super(msg);
    }
}

public class Code3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double temp = sc.nextDouble();

        try {
            System.out.println("the value of temperature is:" + temp);
            if (temp > 40.0) {
                throw new TooHot("weather is too hot!");
            }
            if (temp < 20.0) {
                throw new TooCold("weather is too cold!");
            }
        } catch (TooHot e) {
            System.out.println(e.getMessage());
        } catch (TooCold e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}

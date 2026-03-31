class Factorial {
    static long fact[];

    static long calFact(int x) {
        if (x < 0) {
            throw new IllegalArgumentException("the value of x must be positive!");
        }
        if (x > 20) {
            throw new IllegalArgumentException("the value of x must be less than 21!");
        }
        fact = new long[x + 1];
        return compute(x);
    }

    static long compute(int x) {
        // base case
        if (x == 0 || x == 1) {
            fact[x] = 1;
            return fact[x];
        }
        // reuse calculated value
        if (fact[x] != 0) {
            return fact[x];
        }
        fact[x] = x * compute(x - 1);
        return fact[x];
    }
}

public class Code1 {

    public static void main(String[] args) {
        try {
            int x = Integer.parseInt(args[0]);
            System.out.println("the value of " + x + " is:" + Factorial.calFact(x));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("enter x value as command argument!");
        } catch (NumberFormatException e) {
            System.out.println("enter valid value(only integer) of x as command argument!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
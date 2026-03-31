class A {
}

class B {
}

class T1 implements Runnable {
    A a;
    B b;

    T1(A a, B b) {
        this.a = a;
        this.b = b;
    }

    public void run() {
        synchronized (a) {
            System.out.println("thread 1 locked a!");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }

            System.out.println("thread 1 waiting for b");
            synchronized (b) {
                System.out.println("thread 1 locked b");
            }
        }
    }
}

class T2 implements Runnable {
    A a;
    B b;

    T2(A a, B b) {
        this.a = a;
        this.b = b;
    }

    public void run() {
        synchronized (b) {
            System.out.println("thread 2 locked b!");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }

            System.out.println("thread 2 waiting for a");
            synchronized (a) {
                System.out.println("thread 2 locked a");
            }
        }
    }
}

public class Code3 {

    public static void main(String[] args) {
        A a = new A();
        B b = new B();
        Thread t1 = new Thread(new T1(a, b));
        Thread t2 = new Thread(new T2(a, b));
        t1.start();
        t2.start();
    }
}
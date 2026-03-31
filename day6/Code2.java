class Chat {
    boolean flag = true;

    synchronized void printFromt1(String msg) {
        try {
            if (!flag) {
                wait();
            }
            System.out.println(msg);
            flag = (!flag);
            notify();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void printFromt2(String msg) {
        try {
            if (flag) {
                wait();
            }
            System.out.println(msg);
            flag = (!flag);
            notify();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class T1 implements Runnable {
    Chat c;

    T1(Chat c) {
        this.c = c;
    }

    String a[] = { "a", "c", "e" };

    public void run() {
        for (String s : a) {
            c.printFromt1(s);
        }
    }
}

class T2 implements Runnable {
    Chat c;

    T2(Chat c) {
        this.c = c;
    }

    String a[] = { "b", "d", "f" };

    public void run() {
        for (String s : a) {
            c.printFromt2(s);
        }
    }
}

public class Code2 {

    public static void main(String[] args) {
        Chat c = new Chat();
        Thread t1 = new Thread(new T1(c));
        Thread t2 = new Thread(new T2(c));
        t1.start();
        t2.start();
    }
}

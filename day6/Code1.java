import java.util.Scanner;

class MyThread implements Runnable{
    String n;int x;
    MyThread(String n,int x){
        this.n=n;
        this.x=x;
    }
    public void run(){
        try{
            for(int i=1;i<=x;i++){
                System.out.println(n+"   "+i);
                Thread.sleep(2000);
            }
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
}

public class Code1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no of times the threads will run!");
        int x=sc.nextInt();
        MyThread task1 = new MyThread("MAX",x);
        MyThread task2 = new MyThread("MIN",x);
        MyThread task3 = new MyThread("AVG",x);
    
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);
        Thread t3 = new Thread(task3);

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.NORM_PRIORITY);

        t1.start();
        t2.start();
        t3.start();

        sc.close();
    }
}
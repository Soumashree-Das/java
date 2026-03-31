import java.util.*;

class Outer{
    static int c;
    Outer(int c){
        this.c=c;
    }
    class nonStatic{
        int x ;
        nonStatic(int x){
            this.x=x;
            this.x++;
            c++;
        }
        void displayX(){
            System.out.println("value of non static class instance var:"+x);
            System.out.println("counter:"+c);
        }
    }
    static class Static{
        int y ;
        Static(int y){
            this.y=y;
            this.y++;
            c++;
        }
        void displayY(){
            System.out.println("value of non static class instance var:"+y);
            System.out.println("counter:"+c);
        }
    }
}

public class Code5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of classes you want to generate:");
        int num = sc.nextInt();
        System.out.println("enter the value of counter:");
        int counter = sc.nextInt();
        System.out.println("enter the value of instance var in non static class:");
        int y = sc.nextInt();
        System.out.println("enter the value of instance var in static class:");
        int x = sc.nextInt();
        Outer o = new Outer(counter);

        System.out.println("the static class:");
        Outer.nonStatic ns;
        Outer.Static s;
        for(int i = 0; i < num; i++) {
            ns = o.new nonStatic(x);
            // s = o.new Static(x);
            ns.displayX();
        }

        for(int i = 0; i < num; i++) {
            // ns = o.new nonStatic(x);
            s = new Outer.Static(y);
            s.displayY();
        }
        class Local{
            int z;
            Local(int z){this.z=z;}
            void displayLocal(){
                System.out.println("var from local class:"+this.z);
            }

        }
        System.out.println("enter the value of instance var in static class:");
        int z = sc.nextInt();
        Local l = new Local(z);
        l.displayLocal();
        sc.close();
    }
}
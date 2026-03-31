import java.util.*;

class Stud{
    String n;
    int r;
    double m;
    Stud(int r,String n,double m){
        this.r=r;
        this.n=n;
        this.m=m;
    }

    void display(){
        System.out.println(r+"  "+n+"   "+m);
    }
}

public class Code4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Stud> s = new ArrayList<>();

        System.out.println("enter no. fo students:");
        int size = sc.nextInt();
        for(int i=0;i<size;i++){
            System.out.println("enter the deatils of student:"+(i+1));
            System.out.println("name:");
            String n = sc.next();
            System.out.println("marks:");
            double marks = sc.nextDouble();
            s.add(new Stud(i+1, n, marks));
        }

        for(Stud st:s){
            st.display();
        }
        double sum =0;
        Stud topS = s.get(0);
        for(Stud st:s){
            if(topS.m<st.m){
                topS=st;
            }
            sum+=st.m;
        }

        topS.display();
        System.out.println("avg:"+(sum/size));

        System.out.println("enter roll to remove:");
        int rRmv = sc.nextInt();

        s.removeIf(stud->stud.r==rRmv);

        s.sort((s1,s2)->Double.compare(s2.m, s1.m));
        for(Stud st:s){
            st.display();
        }
        sc.close();
    }
}
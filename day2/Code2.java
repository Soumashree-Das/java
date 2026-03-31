class Time{
    private int hour;
    private int min;
    private int sec;

    Time(int h,int m,int s){
        this.hour=h;
        this.min=m;
        this.sec=s;
    }
    int addSec(Time t){
        return t.sec+this.sec;
    }
    
    int addMin(Time t){
        int sec=addSec(t);
        return (t.min+this.min+sec/60)%60;
    }
    
    int addHour(Time t){
        return (t.hour+this.hour+addMin(t)/60)%60;
    }

    void addTime(Time t){
        System.out.print("total time:"+addHour(t)+":"+addMin(t)+":"+addSec(t)%60);
    }
}
public class Code2{
    public static void main(String[] args){
        Time t1=new Time(1, 60, 60);
        Time t2=new Time(0, 0, 0);

        t1.addTime(t2);

    }
    
}
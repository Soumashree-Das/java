class Box{
    double width,length,height;
    Box(double l,double h,double w){
        this.length=l;
        this.height=h;
        this.width=w;
    }
    Box(double a){
        this.length=this.width=this.height=a;
    }
    double vol(){
        return this.length*this.height*this.width;
    }
}

public class Code1{
    public static void main(String[] args){
        Box b1 = new Box(2,5,1);
        Box b2 = new Box(5);

        System.out.println("b1:"+b1.vol());
        System.out.println("b2:"+b2.vol()); 
    }
}
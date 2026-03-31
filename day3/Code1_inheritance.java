class Shape{
    double length,breadth,height,radius;
    void vol(){}
    void surfaceArea(){}
}

class PP extends Shape{
    PP(double l,double h,double b){
        this.length=l;
        this.breadth=b;
        this.height=h;
    }

    void vol(){
        System.out.print("the vol of pp is :"+this.length*this.breadth*this.height);
    }

    void surfaceArea(){
        System.out.println("the surface area of pp :"+2*(this.length*this.breadth+this.breadth*this.height+this.height*this.length));
    }
}

class Sph extends Shape{
    Sph(double r,double h){
        this.radius=r;
        this.height=h;
    }
    @Override
    void vol(){
        System.out.print("the vol of pp is :"+(4/3.0*Math.PI*this.radius*this.radius*this.height));
    }
    @Override
    void surfaceArea(){
        System.out.println("the surface area of pp :"+4*Math.PI*(this.radius*(this.radius+this.height)));
    }
}

public class Code1_inheritance {
    public static void main(String[] args){
        PP pp = new PP(1,2,3);
        pp.vol();
        pp.surfaceArea();

        Sph sph = new Sph(1,5);
        sph.vol();
        sph.surfaceArea();
    }
}

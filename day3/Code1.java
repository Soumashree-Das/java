class Shape{
    double length,breadth,height,radius;
    Shape(double l,double b,double h){
        this.length=l;
        this.breadth=b;
        this.height=h;
    }

    Shape(double r){
        this.radius=r;
    }

    Shape(double r,double h){
        this.radius=r;
        this.height=h;
    }

    double surfaceAreaPP(){
        return 2*(this.length*this.height+this.height*this.breadth+this.length*this.breadth);
    }

    double surfaceAreaSph(){
        return 4*Math.PI*this.radius*this.radius;
    }

    double surfaceAreaCyl(){
        return  Math.PI*this.radius*(this.radius+this.height);
    }

    double volPP(){
        return this.length*this.height*this.breadth;
    }

    double volSph(){
        return 4*Math.PI*this.radius*this.radius*this.radius/3.0;
    }

    double volCyl(){
        return  Math.PI*this.radius*this.radius*this.height;
    }
}

public class Code1{
    public static void main(String[] args){
        Shape pp = new Shape(1,2,3);
        System.out.println(pp.surfaceAreaPP());
        System.out.println(pp.volPP());
        
        Shape cyl = new Shape(5,1);
        System.out.println(cyl.surfaceAreaCyl());
        System.out.println(cyl.volCyl());
        
        Shape sph = new Shape(5);
        System.out.println(sph.surfaceAreaSph());
        System.out.println(sph.volSph());
        



    }
}
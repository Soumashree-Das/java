class Vehicle{
    protected String licence_number;
    protected int speed;
    protected String color;
    protected String owner_name;

    Vehicle(String l,int s,String c,String o){
        this.color=c;
        this.licence_number=l;
        this.speed=s;
        this.owner_name=o;
    }

    void showData(){
        System.out.println("this is the vehicle class!");
        System.out.println(this.speed);
        System.out.println(this.licence_number);
        System.out.println(this.owner_name);
        System.out.println(this.color);

    }
}

class Bus extends Vehicle{
    String route_no;
    Bus(String l,int s,String c,String o,String r){
        super(l,s,c,o);
        this.route_no=r;
    }
    @Override
    void showData(){
        System.out.println("this is the Bus class!");
        super.showData();
        System.out.println(this.route_no);
    }
}

class Car extends Vehicle{
    String manufacturer_name;
    Car(String l,int s,String c,String o,String manufacturer){
        super(l,s,c,o);
        this.manufacturer_name=manufacturer;
    }
    @Override
    void showData(){
        System.out.println("this is the Car class!");
        super.showData();
        System.out.println(this.manufacturer_name);
    }
}

public class Code4 {
    public static void main(String[] args){
        Vehicle v = new Vehicle("Vehicle001",2300,"red","mrs. Das");
        v.showData();

        Bus b = new Bus("Bus001",2300,"red","mrs. Das","Mr. Das");
        b.showData();

        Car c = new Car("Car001",2300,"red","mrs. Das","Mr. Ghosh");
        c.showData();
    }
}

abstract class Instrument{
    String n;
    Instrument(String n){this.n=n;}
    abstract void play();
}

class SI extends Instrument{
    int nos;
    SI(){
        super("Stringed Instrument");
        this.nos=10;
    }
    SI(int nos,String n){
        super(n);
        this.nos=nos;
    }
    void play(){
        System.out.println(n+" "+nos);
    }
}

class EG extends SI{
    EG(){
        super(10,"Electric Guitar");
    }
    EG(String n,int nos){
        super(nos,n);
    }
    @Override
    void play(){
        System.out.println(n+" "+nos);
    }
}
class EBG extends SI{
    EBG(){
        super(10,"Electric Bass Guitar");
    }
    EBG(String n,int nos){
        super(nos,n);
    }
    @Override
    void play(){
        System.out.println(n+" "+nos);
    }
}

public class Code2{
    public static void main(String[] args){
        SI si = new SI();
        SI si2= new SI(10, "Stringed Instrument parameterized");

        si.play();
        si2.play();

        EG eg = new EG();
        EG eg2 = new EG("Electric Guitar", 6);

        eg2.play();
        eg.play();
        
        EBG EBG = new EBG();
        EBG EBG2 = new EBG("Electric Bass Guitar", 7);

        EBG2.play();
        EBG.play();
    }
}
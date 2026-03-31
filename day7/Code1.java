import java.io.*;

public class Code1 {

    public static void main(String[] args) {
        try{
            DataOutputStream dos = new DataOutputStream(new FileOutputStream("num.dat"));
            DataInputStream din = new DataInputStream(new FileInputStream("num.dat"));

            for(int i=1;i<=100;i++){
                dos.writeInt(i);
            }
            dos.close();

            int sum =0,c=0;
            try{
                while(true){
                    int num = din.readInt();
                    sum+=num;
                    c++;
                    System.out.print(num+"    ");
                }
                
            }catch(EOFException e){}
            System.out.println("");
            din.close();

            System.out.println("sum"+sum);
            System.out.println("count"+c);
        }catch(IOException e){
            System.out.println(e);
        }
    }
}
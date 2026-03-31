import java.io.*;

public class Code3 {

    public static void main(String[] args) {
        try{
            BufferedReader br = new BufferedReader(new FileReader("input.txt"));
            BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"));

            String l;
            while((l=br.readLine())!=null){
                bw.write(l);
                bw.newLine();
            }
            bw.close();
            br.close();
        }catch(IOException e){
            System.out.println(e);
        }
    }
}
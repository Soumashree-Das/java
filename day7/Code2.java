import java.util.*;
import java.io.*;

public class Code2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder para = new StringBuilder();
        String line;
        int wc=0,lc=0,cc=0;

        while(true){
            line=sc.nextLine();
            if(line.equalsIgnoreCase("end"))break;
            para.append(line).append("\n");
        }

        try{
            FileWriter fw = new FileWriter("input.txt");
            fw.write(para.toString());
            fw.close();

            BufferedReader br = new BufferedReader(new FileReader("input.txt"));
            String cl;
            while((cl=br.readLine())!=null){
                lc++;
                cc+=cl.length();
                String words[] = cl.trim().split("\\s+");
                if(!cl.trim().isEmpty()){
                    wc+=words.length;
                }
            }
            br.close();
        }catch(IOException e){
            System.out.println(e);
        }
        sc.close();
        System.out.println(cc);
        System.out.println(wc);
        System.out.println(lc);
    }
}
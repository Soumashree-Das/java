import java.util.Scanner;

public class Code2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //nullpointerexception
        
        // System.out.println("enter a string:");
        // String str = sc.next();

        // if(str.equals("NULL")){
        //     str = null;
        // }
        // try{
        //     System.out.println(str.length());
        // }catch(NullPointerException e){
        //     System.out.println("nullpointer exception caught!"+e.getMessage());
        // }

        // //array index out of bounds exception
        // int n = sc.nextInt();
        // int a[] = new int[n];

        // System.out.println("length of the array:"+a.length);
        // System.out.println("enter elements of array!");
        // for(int i=0;i<n;i++){
        //     a[i]=sc.nextInt();
        // }
        // System.out.println("elements of array are:");
        // for(int i=0;i<n;i++){
        //     System.out.print(a[i]+"    ");
        // }
        // System.out.println("");
        // try{
        //     System.out.println("enter an index you want to access(starting from 1):");
        //     int x = sc.nextInt();
        //     System.out.println(a[x-1]);
        // }catch(ArrayIndexOutOfBoundsException e){
        //     System.out.println("starting from 1 enter value of index strictly less than "+(n+1));
        // }

        //number format exception
        try{
            double x = Double.parseDouble(args[0]);
            System.out.println(x);
        }catch(NumberFormatException e){
            System.out.println("enter a valid number");
        }
        sc.close();

    }
}

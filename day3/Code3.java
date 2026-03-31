import java.util.*;
public class Code3 {
    static int BS(int arr[],int x,int high,int low){
        if(low>high) return -1;

        int mid = low+((high-low)/2);

        if(arr[mid]==x) return mid;
        else if(arr[mid]<x)return BS(arr,x,high,mid+1);
        else if(arr[mid]>x)return BS(arr,x,low,mid-1);
        else return -1;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array!");
        int size=sc.nextInt();
        
        int arr[] = new int[size];
        System.out.println("enter the elements of the array!");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("the elements of the array are :-");
        Arrays.sort(arr);
        for(int i=0;i<size;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println("enter the element you want to find in the array!");
        int x=sc.nextInt();
        
        System.out.println(BS(arr,x,size-1,0));    
        sc.close();
    }
}

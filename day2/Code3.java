import java.util.Scanner;

class MatrixMultiplication{
    int r1,r2,c1,c2;
    int A[][];
    int B[][];
    Scanner sc =new Scanner(System.in);

    void takeInput(){
        System.out.println("Enter the number of rows and columns for mat1:");
        this.r1=sc.nextInt();
        this.c1=sc.nextInt();
        this.A = new int[this.r1][this.c1];
            
        System.out.println("Enter the elements of matrix A:");
        for(int i=0;i<this.r1;i++){
            System.out.println("enter the elements of row:"+(i+1));
            for(int j=0;j<this.c1;j++){
                System.out.println("enetr elements of col:"+(j+1));
                A[i][j]=sc.nextInt();
            }
        }

        System.out.println("matrix A is:");
        for(int i=0;i<this.r1;i++){        
            for(int j=0;j<this.c1;j++){
                System.out.print(A[i][j]+"  ");                
            }
            System.out.println("");
        }

        System.out.println("Enter the number of rows and columns for mat1:");
        this.r2=sc.nextInt();
        this.c2=sc.nextInt();
        this.B = new int[this.r2][this.c2];

        System.out.println("Enter the elements of matrix B:");
        for(int i=0;i<this.r2;i++){
            System.out.println("enter the elements of row:"+(i+1));
            for(int j=0;j<this.c2;j++){
                System.out.println("enetr elements of col"+(j+1));
                B[i][j]=sc.nextInt();
            }
        }

        System.out.println("matrix B is:");
        for(int i=0;i<this.r2;i++){            
            for(int j=0;j<this.c2;j++){
                System.out.print(B[i][j]+"  ");                
            }
            System.out.println("");
        }
    }

    void multiplyMatrix(){
        if(c1!=r2){
            System.out.println("matrxi multiplication not possible!");
            return;
        }
        int C[][]= new int[r1][c2];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                for(int k=0;k<c2;k++){
                    C[i][k]+=A[i][j]*B[j][k];
                }
            }
        }
        System.out.println("after multiplying the new matrix is:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(C[i][j]+"  ");
            }
            System.out.println(" ");
        }
    }
}

public class Code3 {
    public static void main(String[] args){
        MatrixMultiplication m = new MatrixMultiplication();
        m.takeInput();
        m.multiplyMatrix();
    } 
}

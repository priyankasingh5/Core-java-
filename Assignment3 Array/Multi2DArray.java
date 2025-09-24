 import java.util.Scanner;

public class Multi2DArray {
    public static void main(String[] args) {
        int a[][]=new int [2][2];
        int b[][]=new int [2][2];
        int c[][]=new int [2][2];
        Scanner r =new Scanner(System.in);
        System.out.print("Enter Fist Matrix" );
        for(int i=0;i<2;i++)//row
        {
            for(int j=0;j<2;j++)//column
            {
                a[i][j]=r.nextInt();
            }
        }
         System.out.print("Enter second Matrix" );
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
            {
                b[i][j]=r.nextInt();
            }
        }
        System.out.print("First Matrix:\n");
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.print("\n");
        }
            System.out.print("Second Matrix:\n");
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
            {
                System.out.print(b[i][j]+" ");
            }
            System.out.print("\n");
        }
        System.out.print("Multiplication of  Matrix:\n");
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
            {
                c[i][j]=a[i][j]*b[i][j];
                System.out.print(c[i][j]+ " ");
            }
System.out.print("\n");
        }
    }
}
 
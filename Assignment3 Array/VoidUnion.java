import java.util.Scanner;

public class VoidUnion {

        public static void main(String[] args) 
    {
        int a[][]=new int [2][2];
        int b[][]=new int [2][2];
        int c[][]=new int [2][2];
        Scanner r=new Scanner(System.in);
        System.out.println("Enetr a Mtrix");
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
          {
            a[i][j]=r.nextInt();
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
        System.out.println("Enetr second Mtrix");
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
          {
            b[i][j]=r.nextInt();
          }
        }
        System.out.print("second Matrix:\n");
       for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
            {
                System.out.print(b[i][j]+" ");
            }
            System.out.print("\n");
        }
        }
    }
    
    
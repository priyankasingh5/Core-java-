import java.util.Scanner;
public class Transpose {
    public static void main(String[] args) {
        int a[][]=new int[2][2];
        Scanner r =new Scanner(System.in);
        System.out.print("Enter Array Data:");
        for(int i=0;i<=1;i++)
        {
            for(int j=0;j<=1;j++)
            {
                a[i][j]=r.nextInt();
            }
        }
        System.out.print("Array Matrix:");
        for(int i=0;i<=1;i++)
        {
            for(int j=0;j<=1;j++)
            {
                System.out.print(a[i][j] +" ");
            }
            System.out.print("\n ");
        }
        System.out.print("Transpose Matrix");
        for(int i=0;i<=1;i++)
        {
            for(int j=0;j<=1;j++)
            {
                System.out.print(a[j][i]);
            }
            System.out.print("\n ");
    }
}
}
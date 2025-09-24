import java.util.Scanner;

public class TriangleSum {
    
     public static void main(String[] args) {
        int a[][]=new int [3][3];
        
        Scanner r =new Scanner(System.in);
        System.out.print("Enter Fist Matrix" );
        for(int i=0;i<3;i++)//row
        {
            for(int j=0;j<3;j++)//column
            {
                a[i][j]=r.nextInt();
            }
        }
         System.out.print("First Matrix:\n");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.print("\n");
        }
        int upperSum=0;
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
             {
            //     if(i>=j){
            //         lowerSum+=a[i][j];
            //     }
                if(i<=j){
                    upperSum+=a[i][j];
                }  
            }
        }
        //  System.out.println("Lower Triangle Sum: " + lowerSum);
        System.out.println("Upper Triangle Sum: " + upperSum);
     }
}

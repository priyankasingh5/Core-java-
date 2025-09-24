import java.util.Scanner;

class SqrPattern {
    public static void main(String[] args) {
        int i,j,n;
        Scanner sp=new Scanner(System.in);
        System.out.print("Enter The number for pattern : ");
        n=sp.nextInt();
        for(i=1;i<=n;i++)
        {
             for(j=1;j<=n;j++){
            System.out.println(" * ");
              }
               System.out.print(" ");
        }
    }
}

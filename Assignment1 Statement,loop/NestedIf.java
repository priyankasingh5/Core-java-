import java.util.Scanner;

class NestedIf {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter first number : ");
    int n1 =sc.nextInt();
    System.out.println("Enter second number :");
    int n2 =sc.nextInt();

    if(n1>=n2)
    {
        if(n1==n2)
        {
            System.out.println("Result :"+n1+n2);
        }
        else
        {
            System.out.println("Result :"+n1+n2);
        }
    }
    else{
        System.out.println("Result :"+n1+n2);
    }
   } 
}

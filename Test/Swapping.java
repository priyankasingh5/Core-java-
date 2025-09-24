import java.util.Scanner;
public class Swapping {
    public static void main(String[] args) {
        Scanner sp=new Scanner(System.in);
        System.out.println("Print First number :");
        int a= sp.nextInt();
        System.out.println("Print Second number :");
        int b= sp.nextInt();
        System.out.println("Before swapping : a ="+a+",b="+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping : a ="+a+",b="+b);
    }
}

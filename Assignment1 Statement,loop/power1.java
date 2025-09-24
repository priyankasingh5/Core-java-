 import java.util.Scanner;
 import java.lang.Math;// Math method need type casting 
public class power1 {
   public static void main(String[] args) {
        int base;
        int power;
        Scanner sc =new Scanner(System.in);
    System.out.println("Enetr base and power :");
base=sc.nextInt();
power=sc.nextInt();
double result=Math.pow(base, power);
//  int result=(int)Math.pow(base, power);//for typecasting 
System.out.println(base+" power is : "+power+" = "+result);
}
}
import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        int base;
        int power;
        long result=1;
        Scanner sc =new Scanner(System.in);
    System.out.println("Enetr base and power");
base=sc.nextInt();
power=sc.nextInt();
for( int i=0;i<power;i++)
{
result*=base;
System.out.println(base+" power is "+ power + " : "+result);//print one by one power value 2 power is 3:2,2 power is 3:4,2 power is 3:8
}
System.out.println(base+" power is "+ power + " : "+result);//print only once time power value 
}
}

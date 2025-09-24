import java.util.Scanner;

public class Hcf {
    public static void main(String[] args) {
        int a,b,i,hcf=0;

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter First and Second number for hcg/Gcd : ");
        a=sc.nextInt();
        b=sc.nextInt();

        for(i=1; i<=a || i<=b; i++)
        {
            if(a%i== 0 && b%i==0)
            hcf=i;
        }
        System.out.println("HCf of given number is : "+hcf);
    }
}


// while(a != b) {
//     if(a > b)
//         a = a - b;
//     else
//         b = b - a;
// }

import java.util.Scanner;
public class reverseNo{

    public static void main(String[] args) {
        int num;
        int reversed =0;
        Scanner sp = new Scanner(System.in);
        System.out.print("Enter number : ");
        num = sp.nextInt();
        while(num!=0)
        {
            int digit =num%10;//for get last 
             reversed = reversed * 10 + digit;//for build reverse number
             num =num/10; // for remove last digit
        }
         System.out.println("Reversed number: " + reversed);
    }  
}



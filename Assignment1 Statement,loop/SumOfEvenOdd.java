import java.util.Scanner;

public class SumOfEvenOdd {
    public static void main(String[] args) {
        int num;
        int SumOfEven = 0;
        int SumOfOdd = 0;
        Scanner sp = new Scanner(System.in);
        System.out.print("Enter natural numbers : ");
        num = sp.nextInt();
        
        for(int i=1;i<=num;i++)
        {
            if(i%2==0){
                SumOfEven=SumOfEven+i;
            }
            else{
                SumOfOdd=SumOfOdd+i;
            }
        }
        System.out.println("Sum of even number : "+SumOfEven);
        System.out.println("Sum of odd number : "+SumOfOdd);
    }
}
     


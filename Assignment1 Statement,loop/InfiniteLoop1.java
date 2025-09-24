//Program to calculate the sum of numbers(10 numbers max)
//If the user enters a negative number , it's not added to the result


public class InfiniteLoop1 {


    public static void main(String[] args) {
        int i=1;
        double number ,sum=0.0;
        do
        {
            System.out.println("Enter the number :");
            number =new java.util.Scanner(System.in).nextInt();
            if(number <0.0)
            {
                break;
            }
            sum +=number;
        }
        while(true);
        System.out.println("The sum of numbers are = "+sum);
    }
}



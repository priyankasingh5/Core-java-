//Program to calculate the sum of first n natural numbers
// positive integers 1,2,3,4,6,...........
public class Sum {
   public static void main(String[] args)throws java.io.IOException {
    int num , count,sum =0 ;
    System.out.println("Enter a natural number : ");
    num=new java.util.Scanner(System.in).nextInt();
    //for loop terminates when num is less than count

    for(count = 1;count <= num ;count++)
    {
        sum+=count;
    }
    System.out.println("sum : "+sum);
   } 
}

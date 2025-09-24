public class SumOfNaturalNo {
    public static void main(String[] args) {
      System.out.println("Enter Natural Number"); 
      int number=new java.util.Scanner(System.in).nextInt();
       int sum=0;
       for(int i=1;i<=number;i++)
       sum=sum+i;
       System.out.println(sum);


    }
}

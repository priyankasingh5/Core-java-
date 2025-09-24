public class Factorial {
    public static void main(String[] args) {
        System.out.println("Enter of num :");
        int num = new java.util.Scanner(System.in).nextInt();
        int factorial = 1;
        for (int i = 1; i <= num; i++)
            factorial *= i;
        {
            System.out.println("factorial of " + num + " is :" + factorial);
        }
    }
}

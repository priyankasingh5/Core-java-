import java.util.Scanner;

class PrimeNo {
    public static void main(String[] args) {
        int num;
        Scanner sp = new Scanner(System.in);
        System.out.println("Enter number : ");
        num = sp.nextInt();
        if (num % 2 == 0) {
            System.out.println("Prime No..");
        } else {
            System.out.println("Not a prime No..");
        }
    }
}

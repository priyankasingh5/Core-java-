import java.util.Scanner;

class PosNegative {
    public static void main(String[] args) {

        int num;
        Scanner sp = new Scanner(System.in);
        System.out.println("Enter number : ");
        num = sp.nextInt();
        if (num > 0) {
            System.out.println("This is Positive Number");
        } else {
            System.out.println("This is Negative Number");

        }

    }

}

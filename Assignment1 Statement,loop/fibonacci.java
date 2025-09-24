import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        int i, n;
        // initialize first first and second terms
        int t1 = 0, t2 = 1;

        // initialize the next term(3rd term)
        int nextTerm = t1 + t2;

        // get no. of terms from user
        Scanner sp = new Scanner(System.in);
        System.out.println("Enter the number of terms : ");
        n = sp.nextInt();

        // Print the first two term t1 and t2
        System.out.println("Fibonacci series : " + t1 + " " + t2);

        // print 3rd to nth terms
        for (i = 3; i <= n; i++) {
            System.out.println(" " + nextTerm);
            t1 = t2;
            t2 = nextTerm;
            nextTerm = t1 + t2;

        }

    }
}

public class NewException1 {

    public static void main(String[] args) {
        try {
            int x = 10 / args.length;
            System.out.println("x = " + x);

            int z[] = new int[args.length];
            z[10] = 100; // may throw ArrayIndexOutOfBoundsException
        } catch (Exception e) {
            System.out.println("Exception caught: " + e);
 }
}
}
/*Exception caught: java.lang.ArithmeticException: / by zero */
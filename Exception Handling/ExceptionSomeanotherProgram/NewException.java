public class NewException {

    public static void main(String... s) {
        try {
            int x = 10 / s.length;
            System.out.println(x);
            int z[] = new int[s.length];
            z[10] = 100;
        } catch (Exception e) {
            if (e instanceof ArithmeticException) {
                System.out.println(e + "ArithmeticException");
            }
            if (e instanceof ArrayIndexOutOfBoundsException) {
                System.out.println(e + "AIOBE");
            }
        }
        // catch(ArithmeticException e) 
        //   {
    //}

}
}

/*java.lang.ArithmeticException: / by zeroArithmeticException */
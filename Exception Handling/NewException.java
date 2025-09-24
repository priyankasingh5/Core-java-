class NewException {

    public static void main(String[] args) {
        try {
           // int x = 10 / args.length;
            int x = 10 /7;/*1 */
            System.out.println(x);
            int z[] = new int[args.length];
            z[10] = 100;
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println(e + " jajajajaja");
        } catch (Error e) {
            System.out.println("Error: " + e);
        } catch (Throwable e) {   // keep last, handles anything not caught above
            System.out.println("Throwable: " + e);
        }
    }
}

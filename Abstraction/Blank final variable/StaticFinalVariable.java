
class StaticFinalVAriable {

    final static int x;   // declared but not assigned

    static {
        x = 10;           // assigned only once in static block
    }

    public static void main(String s[]) {
        System.out.println(x);
    }
}

/*10 */

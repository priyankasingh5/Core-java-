
public class Temp2 {

    public static final char[] X = null;

    public static void main(String[] args) {
        //int x = 10 / 0; zero devide nahi karna
        int x = 10 / 2;
        System.out.println(x);
        System.out.println("This will not be printed");
    }

    public char[] x;

    public void show(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'show'");
    }
}
/*5
This will not be printed */

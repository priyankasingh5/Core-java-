
import java.io.IOException;
import java.util.*;

public class MyScanner1 {

    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(System.in);
        int i = s.nextInt();
        double d = s.nextDouble();
        float f1 = s.nextLong();
        long ll = s.nextLong();
        System.out.println(i + ll + f1 + d);
    }
}


/*output dena hai 
 * 5
4
7
8
24.0

 */

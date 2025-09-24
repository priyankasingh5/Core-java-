
import java.io.*;

public class MyClient2 {

    ObjectOutputStream dout;

    @SuppressWarnings("UseSpecificCatch")
    public MyClient2() {
        try {
            Emp e1 = new Emp("appsquadz noida ", 10, 5, 20, 100);
            Emp e2 = new Emp("lalu ", 13, 5, 20, 100);
            dout = new ObjectOutputStream(new FileOutputStream("appsquadz4.txt"));
            dout.writeObject(e1);
            dout.writeObject(e2);
            dout.flush();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new MyClient2();
    }
}

/*Client2 */
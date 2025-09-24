
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class MyClient1 {

    ObjectOutputStream dout;

    public MyClient1() {
        try {
            Emp e1 = new Emp("Codesquare noida", 10, 5, 20, 100);
            dout = new ObjectOutputStream(new FileOutputStream("appsquadz3"));
            dout.writeObject(e1);
            dout.flush();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new MyClient1();
    }
}

/*Exception in thread "main" java.lang.NoSuchFieldError: Class Emp does not have member field 'int z'
        at Emp.<init>(Emp.java:19)
        at MyClient1.<init>(MyClient1.java:11)
        at MyClient1.main(MyClient1.java:21)
 */
 /*
  MyClient1.java
  MyClient2.java
  emp.java
  Base.java
  MyServer.java
  MyServer1.java
 */

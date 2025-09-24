
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

class DataRead {

    public static void main(String args[]) throws IOException {
        try (DataInputStream din = new DataInputStream(new FileInputStream("appsquadz4.txt"))) {
            String s = " ";
            while (s != null) {
                s = din.readLine();
                if (s != null) {
                    System.out.println(s);
                }
            }
        }
    }
}
/*hjmkkstostop */

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class DataStream {

    public static void main(String[] args) throws IOException {
        DataInputStream din = new DataInputStream(System.in);
        FileOutputStream fout = new FileOutputStream("appsquadz4.txt");
        DataOutputStream dout = new DataOutputStream(fout);
        String s = " ";
        while (!s.equals("stop")) {
            s = din.readLine();
            System.out.println(s);
            // dout.writeUTF(s);
            // dout.writeUTF(s); encrypted way me aata hai
            dout.writeBytes(s);// pikulalusalustop
            // dout.writeChars(s); l a l p i
            // UTF=Unicode Text Formate
            // dout.flush();
        }
        din.close();
        dout.close();
    }
}
/*g
  g
h
h
stop
stop
 */
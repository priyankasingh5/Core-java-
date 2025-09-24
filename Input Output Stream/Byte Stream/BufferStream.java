
import java.io.*;

class BufferStream {

    public static void main(String[] args) throws IOException {
        String srcFile = "Appsquadz.txt";
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(srcFile))) {
            // Read one byte at a time and display it
            byte byteData;
            while ((byteData = (byte) bis.read()) != -1) {
                System.out.print((char) byteData);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
/*h
r
t
m
stop */
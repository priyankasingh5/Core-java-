
import java.io.*;
import javax.imageio.IIOException;

class ThrowsException {

    static void show() throws IOException {
        throw new IIOException("Throws example");
    }

    public static void main(String[] args) {
        {
            try {
                show();
            } catch (IOException e) {
                System.out.println(e + "main method");
            }
            System.out.println("After show");
        }
    }
}
/*After show */
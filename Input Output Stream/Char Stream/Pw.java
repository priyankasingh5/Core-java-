
import java.io.*;

public class Pw {

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter("abc1.txt"));
        pw.println("hello");
        pw.println("hey");
        pw.println("hhiiii");
        pw.close();
        System.out.println("File created");

    }
}
//PrintWriter(Writer t);
/*File created */
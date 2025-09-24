
import java.io.*;

public class MyByteWriter {

    public static void main(String[] args) throws IOException//All I/O programe me I/O Exception ayegi jarur 
    {
        ByteArrayOutputStream fw = new ByteArrayOutputStream();
        String s = "India is good country ...";
        byte ch[] = s.getBytes();
        for (int i = 0; i < ch.length; i++) {
            fw.write(ch[i]);//fw.write(ch);
        }        //fw.writeTo(OutputStream o);
        fw.writeTo(new FileOutputStream("rabri11.txt"));
        fw.writeTo(new FileOutputStream("rabri12.txt"));
        System.out.println(fw.toString());
        byte z[] = fw.toByteArray();
        ByteArrayInputStream fr = new ByteArrayInputStream(z);
        int i = 0;
        while ((i = fr.read()) != -1) {
            System.out.print((char) i);
        }
    }
}


/*India is good country ...
India is good country ... */
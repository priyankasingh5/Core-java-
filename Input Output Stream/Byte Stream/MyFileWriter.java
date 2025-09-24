
import java.io.*;

class MyFileWriter {

    public static void main(String[] args) throws IOException {

        FileOutputStream fw = new FileOutputStream("Lalu.txt");//Write Mode(Override(Double print/same) hoga to lost data)
        //FileOutputStream fw=new FileOutputStream("Lalu.txt",true);//Append Mode(Data append not override)
        //FileOutputStream fw=new FileOutputStream("C:\\Java/Lalu2.txt");//Write Mode(for write to other folder )
        //FileOutputStream fw=new FileOutputStream("e:\\f2/Lalu2.txt",true);//Append Mode(for write to other folder )

        String s = "India is a good country .";//Write karne ke liye pahle byte code me badalna Padega

        byte ch[] = s.getBytes();
        // fw.write(ch);
        //System.out.println(ch);
        for (int i = 0; i < ch.length; i++) {
            fw.write(ch[i]);
        }
        fw.close();
        System.out.println("File created Successfully ...");
    }
}

class MyFileReader {

    public static void main(String[] args) throws IOException {
        FileInputStream fr = new FileInputStream("lalu.txt");
        //FileInputStream fw=new FileInputStream(new File("e:\\f2/Lalu2.txt",true));
        int i = 0;

        while ((i = fr.read()) != -1) {
            System.out.println((char) i);
        }
        fr.close();
    }
}

class MyFileReader1 {

    public static void main(String[] args) throws IOException {
        FileInputStream fr = new FileInputStream("Lalu.txt");
        byte b[] = new byte[fr.available()];
        fr.read(b);
        String s = new String(b);
        System.out.println(s);

    }
}

/*File created Successfully ... */
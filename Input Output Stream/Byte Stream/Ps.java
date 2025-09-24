
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

class Ps {

    public static void main(String[] args) throws IOException {
        FileOutputStream fout = new FileOutputStream("Chachi.txt");
        PrintStream ps = new PrintStream(fout);
        //FileOutputStream fout1 = new FileOutputStream("Chacha.txt",true);//true se append hoga chacha
        FileOutputStream fout1 = new FileOutputStream("Chacha.txt");
        PrintStream ps1 = new PrintStream(fout1);
        System.out.println("before");
        PrintStream ps4 = System.out;
        System.setOut(ps);
        System.setErr(ps1);
        System.out.println("chachi 420");
        System.out.println("chachi 840");
        System.err.println("chacha 420");
        System.err.println("chacha 840");
        //System.out=ps4; final hai ye console par value print karata hai , khud se file me bhejenge to error dega seout se kar sakte hai
        System.setOut(ps1);
        System.out.println("chacha 240");
        System.setOut(ps4);
        ps4.println("after");
        System.out.println("via actual out");
    }
}

/*before
after
via actual out */
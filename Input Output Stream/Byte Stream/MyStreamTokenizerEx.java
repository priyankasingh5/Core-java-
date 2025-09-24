
import java.io.IOException;
import java.io.StreamTokenizer;
import static java.io.StreamTokenizer.TT_EOF;
import static java.io.StreamTokenizer.TT_WORD;
import java.io.StringReader;

public class MyStreamTokenizerEx {

    public static void main(String[] args) throws Exception {
        String str = "This is the test, 200 which is simple 50 ";
        String s[] = str.split(" ");
        System.out.println(s.length);
        StringReader sr = new StringReader(str);
        StreamTokenizer st = new StreamTokenizer(sr);
        try {
            while (st.nextToken() != TT_EOF) {
                switch (st.ttype) {
                    case TT_WORD:
                        /*a word has been read */
                        System.out.println("String value : " + st.sval);
                        break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

/*9
String value : This
String value : is
String value : the
String value : test
String value : which
String value : is
String value : simple */

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;

class MyStreamTokenizer {

    public static void main(String[] args) throws IOException {
        FileInputStream fin = new FileInputStream("Chacha.txt");
        InputStreamReader ir = new InputStreamReader(fin);
        StreamTokenizer st = new StreamTokenizer(ir);
        st.eolIsSignificant(true);
        st.wordChars(33, 255);
        st.whitespaceChars(0, 32);
        int token = 0;
        int count = 0;
        int count1 = 0;
        while (true) {
            token = st.nextToken();
            if (token == StreamTokenizer.TT_EOF) {
                break;
            }
            if (token == StreamTokenizer.TT_NUMBER) {
                System.out.println(st.nval + "number");
            }
            if (token == StreamTokenizer.TT_WORD) {
                System.out.println(st.nval + "word");
            }
            if (token == StreamTokenizer.TT_EOL) {
                count1++;
            }
            count++;

        }
        System.out.println("no of words in file = " + ((--count) - (--count1)));
        System.out.println("no of Lines in file = " + (count1));

    }
}

/*0.0word
420.0number
420.0word
840.0number
840.0word
240.0number
no of words in file = 6
no of Lines in file = 2 */
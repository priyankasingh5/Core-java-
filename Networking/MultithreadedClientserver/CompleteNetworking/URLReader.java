import java.io.*;
import java.net.*;
public class URLReader {

    public static void main(String[] args) throws Exception {
        URL google = new URL("http://www.google.com/");
        URLConnection yc = google.openConnection();
        BufferedReader in = new BufferedReader(new InputStreamReader(google.openStream()));
        String inputLine;
        while ((inputLine = in.readLine())!= null) {
            System.out.println(inputLine);
        }
        in.close();
    }
}

/*Google Ki html file banke aa jayegi */

import java.io.*;
import java.net.*;

public class MyServer1 {

    ServerSocket ss;
    Socket s;
    DataInputStream dis;
    DataOutputStream dos;

    public MyServer1() {
        try {
            System.out.println("server started");
            ss = new ServerSocket(10);
            s = ss.accept();
            System.out.println(s);
            System.out.println("CLIENT CONNECTED");
            dis = new DataInputStream(s.getInputStream());
            dos = new DataOutputStream(s.getOutputStream());
            serverChat();
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public static void main(String args[]) {
        new MyServer1();
    }

    public void serverChat() throws IOException {
        String str, s1;
        do {
            str = dis.readUTF();
            System.out.println("Client MESSAGE " + str);
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            s1 = br.readLine();
            dos.writeUTF(s1);
            dos.flush();
        } while (!s1.equals("stop"));
    }
}
/*output
 * server and client both msg
 * java MyServer1
server started
Socket[addr=/127.0.0.1,port=56192,localport=10]
CLIENT CONNECTED
Client MESSAGE hello
hhello
Client MESSAGE
good
Client MESSAGE hbhibihihi
ok
Client MESSAGE sf
hi
Client MESSAGE radhe radhe
radhe radhe
Client MESSAGE radhe shyam
radhe shyam

java MyClient1
56192
Socket[addr=localhost/127.0.0.1,port=10,localport=56192]
hello
SERVER MESSAGE : hhello

SERVER MESSAGE : good
hbhibihihi
SERVER MESSAGE : ok
sf
SERVER MESSAGE : hi
radhe radhe
SERVER MESSAGE : radhe radhe
radhe shyam
SERVER MESSAGE :radheshyam*/

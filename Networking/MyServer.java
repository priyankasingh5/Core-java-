/* add file MyClient1.java
 * add file Myserver1.java //for both masseges getting
 */
import java.io.*;
import java.net.*;

public class MyServer
{
    ServerSocket ss;
    Socket s;
    DataInputStream dis;
    DataOutputStream dos;

    public MyServer()
    {
        try
        {
            System.out.println("Server Started ");
            ss=new ServerSocket(10);
            s=ss.accept();
            System.out.println(s);
            System.out.println("CLIENT CONNECTED");
            dis=new DataInputStream(s.getInputStream());
            dos=new DataOutputStream(s.getOutputStream());
            serverChat();

        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    public static void main(String[] args) 
    {
        new MyServer();
    }
    public void serverChat() throws IOException
    {
        String str;
        do
        {
            str=dis.readUTF();
            System.out.println("Client Massage " +str);
            dos.writeUTF("hello"+str);
            dos.flush();
        }
        while(!str.equals("stop"));
    }

}
//isme sirf client massage kar sakta hai

/*Server Started
Socket[addr=/127.0.0.1,port=58394,localport=10]
CLIENT CONNECTED
Client Massage hello
Client Massage bos
Client Massage dont talk
 */
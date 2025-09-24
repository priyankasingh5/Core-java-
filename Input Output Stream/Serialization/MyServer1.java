//bees saal baad

import java.io.*;

public class MyServer1 {

    ObjectInputStream dis;

    @SuppressWarnings("UseSpecificCatch")
    public MyServer1() {
        try {
            dis = new ObjectInputStream(new FileInputStream("appsquadz4.txt"));
            Emp z = (Emp) dis.readObject();
            Emp z1 = (Emp) dis.readObject();
            System.out.println("name =" + z.name);
            System.out.println("age= " + z.age);
            System.out.println("name= " + z1.name);
            System.out.println("age= " + z1.age);
        } catch (Exception e) {
            System.out.println(e);

        }
    }

    public static void main(String[] args) {
        new MyServer1();
    }
}

//Client2.java addd
/*
name =appsquadz noida 
age= 10
name= lalu
age= 13 */
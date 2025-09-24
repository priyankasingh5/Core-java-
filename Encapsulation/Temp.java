
public class Temp {

    int x = 10;

    void show(int y) {
        System.out.println(x);
        System.out.println(y);
    }

    public static void main(String args[]) {
        Temp t1 = new Temp();
        t1.show(20);
    }
}

/*10
20 */

class Dot {

    int x = 10;

    void show(int x, Dot z) {
        System.out.println(z.x);
        System.out.println(x);
    }

    public static void main(String args[]) {
        Dot t1 = new Dot();
        t1.show(20, t1);
        {
            System.out.println(t1.x);
        }
    }
}
/*10
20
10 */
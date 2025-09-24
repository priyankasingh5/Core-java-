
class Dot2 {

    int x = 10;

    void show(Temp This, int y) {
        System.out.println(this.x);
        System.out.println(y);
    }

    public static void main(String args[]) {
        Temp t1 = new Temp();
        System.out.println(t1.x);
        t1.show(20);

    }
}
/*10
10
20 */
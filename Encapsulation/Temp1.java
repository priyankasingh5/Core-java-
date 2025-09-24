
class Temp1 {

    int x = 10;

    void show(int y) {
        System.out.println(this.x);
        System.out.println(y);
    }

    public static void main(String args[]) {
        Temp1 t1 = new Temp1();
        System.out.println(t1.x);
        t1.show(20);
    }
}

/*
10
10
20 */
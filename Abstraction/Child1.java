
abstract class Base {

    int x;
    int y;

    void show() {
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }

    abstract void display();
}

class MyRegister {

    void register(Base b) {
        b.display();
        b.show();  // also call show()
    }
}

class Child1 extends Base {

    void get(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    void display() {
        System.out.println("display");
    }

    public static void main(String... s) {
        Child1 c1 = new Child1();
        c1.get(10, 20);   // set values for x and y
        MyRegister mr = new MyRegister();
        mr.register(c1);
    }
}
/*
display
x = 10
y = 20
 */

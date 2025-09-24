
class Temp {

    static Demo d;

    static {
        System.out.println("Static block from Temp");
        d = new Demo();
    }
}

class Demo {

    void show(int x) {
        System.out.println(x);
    }
}

class Temp1 {

    public static void main(String[] args) {
        Temp.d.show(10);
    }
}

/*
Static block from Temp
10
 */
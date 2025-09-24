
class Throwable1 extends Object {

    String s;

    public String toString() {
        return s;
    }
}

class MyException extends Throwable1 {

    MyException(String s) {
        this.s = s;
    }
}

class Temp4 {

    public static void main(String[] args) {
        MyException e = new MyException("hello");
        System.out.println(e);  // calls toString()
    }
}

class Age extends MyException {

    String s;

    Age(String s) {   // ✅ Proper constructor
        super(s);     // initialize parent also
        this.s = s;
    }

    @Override
    public String toString() {
        return s;
    }
}
/*hello */
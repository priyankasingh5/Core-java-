
class MyThrowable {

    String s;

    public String toString() {
        return s;
    }
}

class MyException extends MyThrowable {

    MyException(String s) {
        this.s = s;
    }

    public void printStackTrace() {
        System.out.println("Custom stack trace handling... " + s);
    }
}

class Temp3 {

    public static void main(String[] args) {
        MyException e = new MyException("hello");
        System.out.println(e);
        e.printStackTrace();
    }
}


/*hello
Custom stack trace handling... hello */
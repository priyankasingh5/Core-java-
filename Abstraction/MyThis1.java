
class MyThis1 {

    int x = 10;

    void get(int x, MyThis1 z) {
        System.out.println("Local x = " + x);   // method parameter
        System.out.println("Object x = " + z.x); // instance variable from passed object
    }

    public static void main(String[] args) {
        MyThis1 mt1 = new MyThis1();
        MyThis1 mt2 = new MyThis1();
        mt2.x = 50;  // changing x in second object

        // calling get() on mt1
        mt1.get(20, mt2);
    }
}
/*Local x = 20
Object x = 50 */

class ReturnType {

    static void show(int x) {
        System.out.println("no return type");

    }

    static int show1(int z) {
        System.out.println("with return type");
        return z;
    }

    public static void main(String args[]) {
        show('a');
        show1(200);
        int a = show1(10);

        System.out.println(a);
    }
}

/*no return type
with return type
with return type
10 */


class SameArguments {

    static void main(int x, long f) {
        System.out.println("int long Arguments");
    }

    static void show(long x, int z) {
        System.out.println(" long int Arguments");
    }

    public static void main(String args[]) {
        //show(10, 10L);// error
        show(10L, 10);// long int
        show(10, 10);// int long
    }
}
/* long int Arguments
 long int Arguments */
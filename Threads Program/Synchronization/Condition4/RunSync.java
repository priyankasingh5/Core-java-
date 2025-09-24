class RunSync {

    public static void main(String s[]) {
        Shared st = new Shared();
        CustomThread t1 = new CustomThread(st, "one");
        CustomThread1 t2 = new CustomThread1(st, "two");
    }
}
/*Starting in method  one 10
Exit from method  one 10
Starting in method  two 20
Exit from method  two 20 */
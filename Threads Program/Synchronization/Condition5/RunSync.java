class RunSync {

    public static void main(String s[]) {
        Shared st = new Shared();
        CustomThread t1 = new CustomThread(st, "one");
        CustomThread1 t2 = new CustomThread1(st, "two");
        // CustomThread1 t3 = new CustomThread1(st, "three");
    }
}

/*
 * Starting in method one 10
 * Starting show1 two 10
 * Ending show1 two 10
 * Exit from method one 10
 */
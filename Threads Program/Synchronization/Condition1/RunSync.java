class RunSync {

    public static void main(String s[]) {
        Shared st = new Shared();
        CustomThread t1 = new CustomThread(st, "one");
        CustomThread1 t2 = new CustomThread1(st, "two");
        CustomThread2 t3 = new CustomThread2(st, "three");

    }
}

/*
 * without synchronized method
 * Starting in method one 10
 * Starting in method two 20
 * Starting in method three 30
 * Exit from method one 30
 * Exit from method two 30
 * Exit from method three 30
 */

/*
 * With synchronized method
 * Starting in method one 10
 * Exit from method one 10
 * Starting in method three 30
 * Exit from method three 30
 * Starting in method two 20
 * Exit from method two 20
 */

/*
 * Starting in method one 10
 * Exit from method one 10
 * Starting in method three 30
 * inside add method one
 * Exit from method three 10
 * Starting in method two 20
 * inside add method three
 * Thread Sum of 10, 20=30
 * Exit from method two 1000
 * inside add method two
 * Thread3 sum of 1000 ,2000=3000
 * Thread2 Sum of 100, 200=300
 */

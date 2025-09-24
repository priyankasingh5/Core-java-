
class Shared {
    int x, y;

   synchronized void show(String s, int a)

    {
        x = a;
        System.out.println("Starting in method  " + s + " " + x);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        System.out.println("Exit from method  " + s + " " + x);
    }

    int add(int a, int b) {
        System.out.println("inside add method " + Thread.currentThread().getName());
        x = a;
        y = b;
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        return x + y;
    }
//   void show4(String s, int a) {
//         x = a;
//         System.out.println("Starting in method " + s + " " + x);
//        // Thread.currentThread().suspend();
//         // Thread.currentThread().resume();
//         System.out.println("Exit from method " + s + " " + x);
//     }
 }


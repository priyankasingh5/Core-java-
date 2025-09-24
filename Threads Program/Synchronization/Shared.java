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

   void show1 (String s, int a) {
        System.out.println("Starting show1  " + s + " " + x);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        System.out.println("Ending show1  " + s + " " + x);
    }
}

    // void show2(String s, int a) {
    //     System.out.println("Starting in method  " + s + " " + x);

    //     {
    //         x = a;
    //         System.out.println("starting in block " + s + " " + x);
    //         try {
    //             Thread.sleep(2000);
    //         } catch (Exception e) {
    //         }
    //         System.out.println("exit from block " + s + " " + x);
    //     }
    // }

//     Temp t = new Temp();

//     void show3(String s, int a) {
//         System.out.println("starting in method " + s);

//         {
//             t.ramstatement(s);
//         }
//     }

// class Temp {
//     public char[] x;

//     void ramstatement(String s) {
//         System.out.println("Starting hai mai hooo in Statement  " + " " + s);
//         try {
//             Thread.sleep(2000);
//         } catch (Exception e) {
//         }
//         System.out.println("Ending from the statement  " + " " + s);
//     }
// }

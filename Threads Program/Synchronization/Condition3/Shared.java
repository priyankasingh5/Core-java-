class Shared {
  static int x, y;
  static  synchronized void show(String s, int a)
  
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
}
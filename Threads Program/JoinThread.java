class Thread1 extends Thread {
    Thread1(String s) {
        // super(s);
        start();
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName());
            // System.out.println("hello");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
        System.out.println(getName() + " dead");
    }
}

class Thread2 extends Thread {
    Thread2(String s) {
        // super(s);
        start();

    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName());
            // System.out.println("hay");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
        System.out.println(getName() + " dead");
    }
}

class Thread3 extends Thread {
    Thread3(String s) {
        // super(s);
        start();
    }

    public void run() {
        for (int i = 1; i <= 15; i++) {
            System.out.println(Thread.currentThread().getName());
            // System.out.println("bye" );
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
        System.out.println(getName() + "dead");
    }
}

class JoinThread {
    public static void main(String s[]) {
        Thread1 tl = new Thread1("thread1");
        Thread2 t2 = new Thread2("thread2");
        Thread3 t3 = new Thread3("thread3");

        tl.start();
        t2.start();
        t3.start();
        try {
            tl.join();
            t2.join();
            t3.join();
        } catch (Exception e) {
        }
        for (int i = 1; i <= 2; i++) {
            System.out.println(Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
        System.out.println(Thread.currentThread().getName() + "dead");
    }
}
/*Thread-0
Thread-1
Thread-2
Thread-0
Thread-1
Thread-2
Thread-0
Thread-1
Thread-2
Thread-0
Thread-1
Thread-2
Thread-0 dead
Thread-1
Thread-2
Thread-1
Thread-2
Thread-1
Thread-2
Thread-1
Thread-2
Thread-1
Thread-2
Thread-1 dead
Thread-2
Thread-2
Thread-2
Thread-2
Thread-2
Thread-2dead
 */
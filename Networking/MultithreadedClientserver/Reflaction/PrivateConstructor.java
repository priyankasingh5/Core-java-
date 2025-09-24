import java.lang.reflect.Constructor;

class Temp {
    private Temp() {
        System.out.println("Default constructor");
    }
    void show() {
        System.out.println("show");
    }
    private Temp(int x) {
        System.out.println(x + " via parameter Constructor");
    }
}

class PrivateConstructor {
    public static void main(String[] args) {
        try {
            Class<Temp> clazz = Temp.class;

            // Default private constructor
            Constructor<Temp> cons1 = clazz.getDeclaredConstructor();
            cons1.setAccessible(true);
            Temp t1 = cons1.newInstance();
            t1.show();

            // Parameterized private constructor
            Constructor<Temp> cons2 = clazz.getDeclaredConstructor(int.class);
            cons2.setAccessible(true);
            Temp t2 = cons2.newInstance(10);
            t2.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


/* Default constructor
show
10 via parameter Constructor
show

 */
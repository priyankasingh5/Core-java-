
class Emp {

    static String cname = "tcs";
    String name;
    int salary;

    void get(String e1, int e2) {
        name = e1;
        salary = e2;
    }

    void show() {
        System.out.print(name);
        System.out.print(salary);
        System.out.print(cname);
    }

    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String arg[]) {
        Emp e1 = new Emp();
        System.out.println(e1);
        e1.get("lalu", 101);
        e1.show();
        System.out.print(cname);
        System.out.print(Emp.cname);
        int z = Emp.add(10, 20);
        System.out.println(z);
        z = add(10, 200);
        System.out.println(z);

    }
}

class Demo {

    public static void main(String arg[]) {
        Emp e2 = new Emp();
        e2.get("rabari", 51);
        e2.show();
        int z = Emp.add(10, 30);
        System.out.println(z);
        System.out.println(Emp.cname);
    }
}
/*Emp@4517d9a3
lalu101tcstcstcs30
210
 */

//More Classes
class StaticC {

    static int x;

    public static void main(String s[]) {
        System.out.println(" Static block");
        x = new java.util.Scanner(System.in).nextInt();
    }

    class StaticTest1 {

        public static void main(String s[]) {
            System.out.println("main from static Test1");
            System.out.println(StaticC.x);
            System.out.println("after static block from static Test1");
        }
    }

    class StaticTest2 {

        public static void main(String s[]) {
            System.out.println("main from static Test2");
            System.out.println(StaticC.x);
            System.out.println("after static block from static Test2");
        }
    }
}
/*
 Static block
 */
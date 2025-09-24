
class ViaMethod {

    int x = this.getX();

    int getX() {
        System.out.println(x);
        return 20;
    }

    ViaMethod() {
//x=0; This line is inserted by compiler
//x=this getX() after compilation;
        System.out.println(x);
    }

    public static void main(String s[]) {
        new ViaMethod();
    }
}
/*0
20
 */
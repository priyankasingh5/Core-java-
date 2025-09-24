
class FunctionAsClassName {

    FunctionAsClassName() {
        System.out.println("Default");
    }

    void FunctionAsClassName() {
        System.out.println("Hello");
    }

    public static void main(String s[]) {
        new FunctionAsClassName().FunctionAsClassName();
    }
}
/*Default
Hello */
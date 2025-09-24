
class InitBlock {

    int x;

    {
        this.x = 10;
        System.out.println("init Block");
    }

    InitBlock() {
        System.out.println("Default");
        System.out.println(x);
    }

    InitBlock(int y) {
        System.out.println(x + y);
    }

    public static void main(String s[]) {
//new InitBlock();
        new InitBlock(10);
    }
}
/*init Block
20 */
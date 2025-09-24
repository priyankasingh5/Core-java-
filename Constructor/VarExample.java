// var can be used only with local variable and it can be used as formal parameter 

///and class level variablealso
class VarExample {
//var s=10; //error

    public static void main(String s[]) {
        System.out.println("Enetr the no");
        var days = new java.util.Scanner(System.in).nextInt();
        System.out.println(days);
        System.out.println("Enetr the Name");
        var no = new java.util.Scanner(System.in).nextLine();
        System.out.println(no);
        byte b1 = 10;
        byte b2 = 20;
        var b3 = b1 + b2;
        System.out.println(b3);
        var s1 = new VarExample();
        System.out.println(s1);
        var ch = 10;
//ch=true;
        var z = "hello";
        var b = true;
        System.out.println(ch);
        System.out.println(z);
        System.out.println(b);
        var a = 10;
        var c = 3;
        var d = a / c;
        System.out.println(d);
    }
}

/*Enetr the no
34
34
Enetr the Name
piku
piku
30
VarExample@5fd0d5ae
10
hello
true
3 */

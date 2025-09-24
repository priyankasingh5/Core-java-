
public class Trim1 {

    public static void main(String[] args) {
        String Str = new String("Welcome to Tutorials of String"); // Trim length me space  bhi count karega String sath
        System.out.println(Str);

        System.out.println("before trim " + Str.length());
        System.out.println("Return value");

        String z = Str.trim();
        System.out.println(z);

        System.out.println("after trim" + z.length());

    }
}

/*Welcome to Tutorials of String
before trim 30
Return value
Welcome to Tutorials of String
after trim30 */
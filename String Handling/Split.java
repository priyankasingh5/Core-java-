/*public String[] split(String regex, int limit) 
public String [] split(String regex)
 
*/

public class Split {
    public static void main(String[] args) {
        String Str=new String("Welcome-to-Tutorials-of -String");
        //String Str = new String ("Welcome to Tutorials of string ");

        System.out.println("Return Value : ");
        String s[]=Str.split("-",2);
        for(int i =0;i<s.length;i++)
        {
            System.out.println(s[i]);
        }
        System.out.println(" ");
        s=Str.split("-" ,3);
        System.out.println("Return value :");
        for(int i=0;i<s.length;i++)
        {
            System.out.println(s[i]);
        }
        System.out.println(" ");
        s=Str.split("-",0);
        System.out.println("Return value");
        for(int i=0;i<s.length;i++)
        {
            System.out.println(s[i]);
        }
            System.out.println("");
            s=Str.split("-");
            System.out.println("Return Value :");
            for(int i =0;i<s.length;i++)
            {
                System.out.println(s[i]);
            }
        }
    }
    
/*Return value
Welcome
to
Tutorials
of
String

Return Value :
Welcome
to
Tutorials
of
String
 */

/* public int indexOf(int ch)
 public int indexOf(int ch,int fromIndex)
int indexOf (String str)
int indexOf(String str ,int fromIndex) */
public class IndexOf {
    public static void main(String[] args) {
        String Str=new String("Welcome to Tutorials");
        String SubStr1 = new String("Tutorials");
        String SubStr2 = new String("Sutorials");
        System.out.print("Found Index : ");
        System.out.println(Str.indexOf('o')); //4

          System.out.print("Found Index : ");
        System.out.println(Str.indexOf('o',5)); //9

          System.out.print("Found Index : ");
        System.out.println(Str.indexOf(SubStr1)); 

          System.out.print("Found Index : ");
        System.out.println(Str.indexOf(SubStr1,15)); 

                  System.out.print("Found Index : ");
        System.out.println(Str.indexOf(SubStr2)); 

}
    
}
/*Found Index : 4
Found Index : 9
Found Index : 11
Found Index : -1
Found Index : -1 */

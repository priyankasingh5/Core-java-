public class EndsWidth {
public static void main(String args[])

        {
            String Str = new String("This is really not immutable!!");
            boolean retVal;

            retVal = Str.endsWith("immutable!!");
            System.out.println("Returned Value = " + retVal);

            retVal = Str.endsWith("table");
            System.out.println("Returned Value = " + retVal);

        }
    }

    /*Returned Value = true
Returned Value = false */
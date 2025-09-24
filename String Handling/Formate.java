/* Creating formate Strings :
 You have printf() and formate() methods to print output with formated numbers .the String
 class has an equivalent class method ,formate(),that returns a String object rather than a Printstream object.

 Using string's static formate() method allows you to create a formatted String that you can rules as opposed to a one-time print Statement ;
 */


class Formate {
    public static void main(String[] args) {
        float floatVar=2.4f;
        int intVar=10;
        String stringVar="HIDUSTAN"; 
        System.out.printf("The value of the float variable is = %f ,while the value of the integer variable is =%d, and the string is =%s ",floatVar,intVar ,stringVar);
        String fs=String.format("The value of the float variable is = %f ,while the value of the integer variable is =%d, and the string is =%s ",floatVar,intVar ,stringVar);
        System.out.println( "  ");
        System.out.println(fs);
    }
    }
/*The value of the float variable is = 2.400000 ,while the value of the integer variable is =10, and the string is =HIDUSTAN
The value of the float variable is = 2.400000 ,while the value of the integer variable is =10, and the string is =HIDUSTAN */

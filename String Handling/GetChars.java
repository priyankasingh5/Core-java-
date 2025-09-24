public class GetChars {
    public static void main(String[] args) {
        String Str1 = new String ("Welcome to Tutorials of String");
        char[] Str2 = new char[7];
        char c[]=Str1.toCharArray();
        try{
            Str1.getChars(2,9,Str2,0);
            System.out.println("Copied Value = ");

            for(int i =0;i<Str2.length;i++)
            System.out.println(Str2[i]);
            System.out.println(" ");

            for(int i = 0;i<c.length;i++)
            System.out.println(c[i]);

        }
        catch(Exception ex){
            System.out.println("Raised exception ...... ");
        }
    }
    

}

/* Copied Value =  l
c
o
m
e

t

W
e
l
c
o
m
e

t
o

T
u
t
o
r
i
a
l
s

o
f

S
t
r
i
n
g */

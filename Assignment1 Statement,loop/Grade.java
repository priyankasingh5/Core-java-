//Ifelse Ladder


class Grade
{
public static void main(String s[])
{
System.out.print("Enter marks :");
int marks=new java.util.Scanner(System.in).nextInt();
if(marks>80 && marks<100)
{
System.out.println("Grade A ");
}
else if(marks>80 && marks<100)
{
System.out.println("Grade B ");
}
else if(marks>60 && marks<80)
{
System.out.println("Grade C ");
}
else if(marks>40 && marks<60)
{
System.out.println("Grade D ");
}
else if(marks>30 && marks<40)
{
System.out.println("E ");
}
else 
{
System.out.println("Failed.... ");
}
}
}
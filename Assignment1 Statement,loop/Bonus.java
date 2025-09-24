class Bonus
{
public static void main(String agrs[])
{
	System.out.println("User Salary :");
	int salary=new java.util.Scanner(System.in).nextInt();
	System.out.println("Enter service year:");
int  Year=new java.util.Scanner(System.in).nextInt();
 

if (Year>5)
System.out.println("bonus is :"+(0.05*salary)+ "After bonus :"+(salary+(0.05*salary)));
else
System.out.println("You will not get bonus");
}
}
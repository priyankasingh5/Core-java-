class Discount
{
public static void main(String agrs[])
{
	System.out.println("User Salary");
	int salary=new java.util.Scanner(System.in).nextInt();
	System.out.println("Enter service year:");
int  ServiceYear=new java.util.Scanner(System.in).nextInt();
 

if(ServiceYear>5)
{
System.out.println("bonus is :"+(0.05*salary)+ "After salary :"+(salary+(0.05*salary)));
}
else
System.out.println("You will not get bonus");
}
}


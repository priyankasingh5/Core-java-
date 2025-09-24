public class Square
 {

	public static void main(String[] args) 
	{
		System.out.println("Enter the lenth");
		int l=new java.util.Scanner(System.in).nextInt();
		System.out.println("Enter the breadth");
		int b=new java.util.Scanner(System.in).nextInt();
		if(l==b)
			System.out.println("This is square");
		else
			System.out.println("This is not square");
		
	}
}
	
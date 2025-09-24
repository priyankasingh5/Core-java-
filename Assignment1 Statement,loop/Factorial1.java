 class Factorial1 {
    
    public static void main(String[] args)throws java.io.IOException
    {
        int n,i;
        int fact=1;
        System.out.println("Enter an integer :");
        n= new java.util.Scanner(System.in).nextInt();
        if(n<=0)
         {
            System.out.println("Error Factorial don't exist (negative integer)");
        }
        else
        {
          for(i=1;i<=n;i++)  
          fact *= i;
        }
            System.out.println("factorial of " + n + " is :" + fact);
        
        }
    }



public class TriSsrPencil {
    int i,j,x,n,sp;
    System.out.println("Enter no of size");
    sp=n/2;
    x=n;
    if(n>1 && n%!=0)
    {
        for(i=0;i<n/2+1;i++)
        {
            for(j=0;j<sp+i;j++)
            {
                System.out.print(" ");
            }
        }
        for(j=0;j<x;j++)
        {
            System.out.print("@");
        }
        System.out.println("\n");
        x-=2;
        sp=n-2;
        for(i=0;i<n;i++)
        {
            System.out.println("*");
            for(j=0;j<sp;j++)
            {
                if(i==0)
                System.out.println("*");
                else 
                System.out.println(" ");
            }
            System.out.println("*");
            System.out.println("\n");
        }
    }
    else
    {
        System.out.println("Invalid Input");
    }
}

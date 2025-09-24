public class Pattern23 {
    public static void main(String[] args) {
int i,j,k,n=5;
    for(i=5;i>=1;i--)
    {
        for(j=1;j<=i;j++)
        {
            System.out.print(" ");
        }
        for(k=1;k<=n;k++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
    }
}

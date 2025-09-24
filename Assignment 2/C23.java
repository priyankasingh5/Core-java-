public class C23 {
    public static void main(String[] args) {
        char j;
        int i,n=5;
        for(i=1;i<=n;i++)
        {
            for(j='A';j<='E';j++)
            if(i%2==1)
            {
                System.out.print("* ");
            }
            else
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}

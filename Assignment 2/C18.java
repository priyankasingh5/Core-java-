public class C18 {
    public static void main(String[] args) {
        int i,j,n=5;
        char ch;
        for(i=0;i<=n;i++)
        {
        ch=(char)('A'+i);
        for(j=4;j>=0;j--)
        {
            System.out.print((char)(ch+j)+" ");
        }
        System.out.println();
    }
    }
}

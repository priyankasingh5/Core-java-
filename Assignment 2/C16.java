public class C16 {
    public static void main(String[] args) {
      char starChar;
        int i,j,n=4;
        for(i=0;i<=n;i++)
        {
       starChar=(char)('A'+i);
       for(j=0;j<=n;j++)
       {
        System.out.print((char)(starChar+j)+" ");
       }
       System.out.println();
    }
    }
}

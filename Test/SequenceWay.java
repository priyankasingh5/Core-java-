public class SequenceWay {
    public static void main(String[] args) {
       
        int a = 3;
        int b=4;
        int n=8;
        int i;
        
        for ( i = 0; i<n; i++) {
            int c=a+b;
            System.out.println(a+" "+b+" "+c);
            System.out.println(" ");
            a=c;
            b=b+1;
            
        }
    }
}

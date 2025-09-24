public class Frequencycount {
    public static void main(String[] args) {
        int[] a={10,20,30,40,20,20};
        int freq=0,key=20;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]==key)
            {
                freq++;
            }
        }
        System.out.println("frequency of 10 = "+freq);
    }

}

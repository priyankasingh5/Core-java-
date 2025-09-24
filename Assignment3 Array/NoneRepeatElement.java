public class NoneRepeatElement {
    public static void main(String[] args) {
        int [] arr ={ 9,4,3,2,5,9};
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            boolean isRepeating = false;
            for(int j=0;j<arr.length;j++)
            {
                if(i!=j && arr[i]==arr[j])
                {
                    isRepeating=true;
                    break;
                }
            }
            if(!isRepeating)
            {
                System.out.println("First non-repeating element : "+arr[i]);
                found=true;
                break;
            }
        }
        if (!found) {
            System.out.println("No non-repeating element found.");
         }

    }
}

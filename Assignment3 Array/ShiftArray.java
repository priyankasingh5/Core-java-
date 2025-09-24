public class ShiftArray{
    public static void main(String[] args) {
        int arr[]={8,6,3,7};
        int last =arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            arr[i+1]=arr[i];
        }
        arr[0]=last;
        System.out.println("Modifying array is :");
        for(int x=0;x<arr.length;x++)
        {
            System.out.print(arr[x]+" ");
        }
        }
    }

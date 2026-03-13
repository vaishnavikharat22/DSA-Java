import java.util.Arrays;

public class Reverse {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        System.out.println(Arrays.toString(arr));
        reverse(arr);
        System.out.println(Arrays.toString(arr));
        
    }
    static void reverse(int[] arr)
    {
        int start=0;
        int end=arr.length-1;
        for(int i=start; i<end; i++)
        {
            int temp=arr[i];
            arr[i]=arr[end];
            arr[end]=temp;
            end--;

        }
    }
    
}

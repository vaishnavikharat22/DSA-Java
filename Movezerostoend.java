
import java.util.Arrays;

public class Movezerostoend {
    public static void main(String[] args) {
        int[] arr={1,0,2,3,2,0,0,4,5,1};
        System.out.println(Arrays.toString(arr));
        moveAllZerosToEnd(arr);
        System.out.println(Arrays.toString(arr));

    }
    static void moveAllZerosToEnd(int[] arr)
    {
        int j=-1;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i]==0)
            {
                j=i;
                break;
            }
        }
        for(int i=j+1; i<arr.length; i++)
        {
            if(arr[i]!=0)
            {
                swap(i,j,arr);
                j++;
            }
        }
    }
    static void swap( int first, int second, int[] arr)
    {
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
}

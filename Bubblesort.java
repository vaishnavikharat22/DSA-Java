
import java.util.Arrays;

public class Bubblesort {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int[] arr1={5,4,3,2,1};
        bubblesort(arr);
        bubblesort(arr1);
        
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr1));
    }

    static int bubblesort(int[] arr)
    {
        boolean swapped= false;
        for(int i=0; i<arr.length-1; i++)
        {
            for(int j=1; j<arr.length-i; j++)
            {
                if(arr[j] < arr[j-1])
                {
                    int temp= arr[j];
                    arr[j]= arr[j-1];
                    arr[j-1]=temp;
                    swapped= true;
                }
            }
        }
        if(!swapped)
        {
            System.out.println("Array is already sorted");
            return 1; 
        }

        return 0;
       
    }
}

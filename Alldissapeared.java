
import java.util.ArrayList;
import java.util.List;

public class Alldissapeared {
    public static void main(String[] args)
    {
           int[] arr={4,3,2,7,8,2,3,1};
        //    {7,3,2,4,8,2,3,1}
        //    {3,3,2,4,8,2,7,1}
        //    {2,3,3,4,8,2,7,1}
        //    {3,2,3,4,8,2,7,1}
        //    i++
        //    {3,2,3,4,1,2,7,8}
        //    {1,2,3,4,3,2,7,8}=final ans

           List<Integer> result = findDisappearedNumbers(arr);
           System.out.println("Missing numbers: " + result);
           
    }
    public static List<Integer> findDisappearedNumbers(int[] arr)
    {
        int i=0;
        while(i < arr.length)
        {
            int correct=arr[i]-1;
            if(arr[i] >= 1 && arr[i] < arr.length && arr[i] != arr[correct])
            {
                swap(arr,i,correct);
            }
            else
            {
                i++;
            }
        }
        List<Integer> ans=new ArrayList<>();
        for(int index=0; index<arr.length; index++)
        {
            if(arr[index] != index+1)
            {
                ans.add(index+1);
            }
        }
        return ans;
    }
   static void swap(int arr[], int first, int second)
    {
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
}

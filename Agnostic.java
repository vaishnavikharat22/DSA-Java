public class Agnostic 
{
    public static void main(String[] args) 
    {
        int[] arr={99,88,77,66,55,44,33,22,11};
        int target=44;
        int start=0;
        int end=arr.length-1;
        System.out.println(search(arr, target,start,end));
    }
    static int search(int[] arr,int target, int start, int end)
    {
        
        boolean isAsc=arr[start] < arr[end];
        while(start <= end)
        { 
            int midvalue=start+(end-start)/2;
            if(arr[midvalue]==target)
            {
                return midvalue;
            }
        
            if(isAsc)
           {
             if(target < arr[midvalue])
             {
               return search(arr, target, start, midvalue-1);
             }    
             else
             {
                return search(arr, target, midvalue+1, end);
             }
          }
          else
          {
            if(target > arr[midvalue])
            {
                return search(arr, target, start, midvalue-1);
            }
            else
            {
                return search(arr, target, midvalue+1, end);
            }
          }
        }
        return -1;
    }
}


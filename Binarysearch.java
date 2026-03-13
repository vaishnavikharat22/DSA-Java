public class Binarysearch 
{
    public static void main(String[] args) 
    {
        int [] arr={2,3,5,9,14,16,18};
        int target=15;
        int min=0;
        int max=arr.length-1;
        System.out.println(search(arr,target,min,max));
    }
    static int search(int[] arr, int target, int min, int max)
    {
        
    if(min <= max )
    {
        int mid=(min+max)/2;
        if(target==arr[mid])
        {
            return mid;
        }
        else if(target<arr[mid])
        {
            return search(arr,target,min,mid-1);
        }
        else if(target>arr[mid])
        {
            return search(arr,target,mid+1,max);
        }     
    }
    return arr[max];
  }
}

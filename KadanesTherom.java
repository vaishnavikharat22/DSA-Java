//Maximum subarray sum
public class KadanesTherom {
    public static void main(String[] args) {
        int[] arr={-2,-3,4,-1,-2,1,5,-3};
        int result=maxSubarray(arr);
        System.out.println("Maximum sum is :"+ result);
    }
    static int maxSubarray(int[] arr)
    {
        int sum=0;
        int maxim=Integer.MIN_VALUE;
    
        for(int i=0; i<arr.length; i++)
        {
            sum=sum+arr[i];

            if(sum>maxim)
            {
                maxim=sum;
            }
            if(sum<0)
            {
                sum=0;
            }
        }
        return maxim;
    }
}

import java.util.Arrays;

public class Twosum {
    public static void main(String[] args) {
        int[] arr={2,7,11,15};
        int target=9;
        int[] result=twosum(arr, target);
        System.out.println(Arrays.toString(result));

    }
    static int[] twosum(int[] arr, int target)
    {
        int n=arr.length-1;
        for(int i=0; i<n; i++)
        {
           for(int j=i+1; j<n-1; j++)
           {
              int sum=arr[i]+arr[j];
              if(sum==target)
              {
                 return new int[] {i,j};
              }
              
           }
        }
      return new int[] {-1,-1};
   }
    }
    

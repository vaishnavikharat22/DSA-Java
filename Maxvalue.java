public class Maxvalue 
{
   public static void main(String[] args) {
       int[] arr={99,3,4,25,6,7,8};
       System.out.println(maxrange(arr));
       System.out.println(maxn(arr,1,5));
   }    
   static int maxrange(int[] arr)
   {
      int Maxvalue=arr[0];
      for(int i=1; i<arr.length;i++)
      {
         if(Maxvalue < arr[i])
         {
            Maxvalue=arr[i];
         }
      }
      return Maxvalue;
   }

   static int maxn(int[] arr, int start, int end)
   {
        int maxval=arr[start];
        for(int i=start+1; i<=end; i++)
        {
            if(maxval < arr[i])
            {
                maxval=arr[i];
            }
        }
       return maxval;
   }
}

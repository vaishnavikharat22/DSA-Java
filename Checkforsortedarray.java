public class Checkforsortedarray {
       public static void main(String[] args) {

             int[] arr={2,1,3,4};
             boolean result = check(arr);
             System.out.println(result);

       }

    public static boolean check(int[] arr) {
        for(int i=0; i<arr.length; i++)
        {
            for(int j=i+1; j<arr.length; j++)
            {
                if(arr[i]<arr[j])
                {
                    return true;
                }
            }
        }
        return false;
    }
}


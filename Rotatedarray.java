public class Rotatedarray {
    public static void main(String[] args) {
        int[] arr ={1, 2, 3, 4, 5, 6, 7};
        int k = 10;
        System.out.println("Original array: ");
        System.out.println(java.util.Arrays.toString(arr));
        rotate(arr, k);
        System.out.println(java.util.Arrays.toString(arr));
    }
    public static void rotate (int [] arr, int k)
    {
        int n=arr.length;
        k = k % n;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
       
    }
    static void reverse(int [] arr, int start, int end)
    {
        while(start < end)
        {
            int temp= arr[start];
            arr[start]= arr[end];
            arr[end]= temp;
            start++;
            end--;
        }
    }

}

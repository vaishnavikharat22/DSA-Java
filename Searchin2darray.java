
import java.util.Arrays;

public class Searchin2darray {
    public static void main(String[] args) {
        int[][] arr={
            {21,22,23},
            {12,13},
            {16,17,78}
        };
       int target=17;
       int[] ans=search(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] search(int[][] arr, int target)
    {
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if(arr[i][j]==target)
                {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};        
    }
}

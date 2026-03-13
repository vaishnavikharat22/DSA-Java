
public class BuyandsellStocks {
    public static void main(String[] args) {
        int[] arr={7,1,5,3,6,4};
        int result=maxProfit(arr);
        System.out.println(result);

    }
    static int maxProfit(int[] arr)
    {
        int  mini=arr[0];
        int maxprofit=0;
        int cost;
        for(int i=0; i<arr.length; i++)
        {
            cost=arr[i]-mini;
            maxprofit=Math.max(maxprofit,cost);
            mini=Math.min(mini,arr[i]);
        }
        return maxprofit;
    }
    
}

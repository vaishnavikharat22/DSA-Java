 interface MountainArray
{ 
   public int length();
   public int get(int index);
}
public class Findinmountain implements MountainArray {
     private int[] mountainArray={1,2,3,4,5,3,2};
    public static void main(String[] args) {
        int target=2;
        Findinmountain obj=new Findinmountain();
        System.out.println(search(obj, target));
    }
      public int length()   
    {
        return mountainArray.length;
    }
    public int get(int index)
    {
        return mountainArray[index];
    }
    static int search(MountainArray mountainArray, int target)
    {
        int length=mountainArray.length();
        int peakIndex=peakIndexInMountainarray(mountainArray, 1,length-2);
        int firstTry=orderAgnostic(mountainArray, target, 0, peakIndex);
        if(firstTry != -1)
        {
               return firstTry;
        }
        return orderAgnostic(mountainArray, target, peakIndex + 1,length-1);
        
    }
    static int orderAgnostic(MountainArray mountainArray, int target, int start, int end)
    {
        boolean isAsc= mountainArray.get(start) < mountainArray.get(end);
        while(start <= end)
        {
            int mid=start+(end-start)/2;
            int midval=mountainArray.get(mid);
            if(midval==target)
            {
                 return mid;
            }
            if(isAsc)
            {
                if(target < mountainArray.get(mid))
                {
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }
            }
            else
            {
                if(target > mountainArray.get(mid))
                {
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }
            }
        }
        return -1;
    }
    static int peakIndexInMountainarray(MountainArray mountainArray, int start, int end)
    {
        while(start < end)
        {
            int mid=start+(end-start)/2;
             if(mountainArray.get(mid) > mountainArray.get(mid+1))
             {
                end=mid;
             }
             else
             {
                start=mid+1;
             }
        }
        return start;
    }
}


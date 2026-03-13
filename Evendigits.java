public class Evendigits {
    public static void main(String[] args) {
        int[] nums={12,333,2314,1,233,2567};
        System.out.println(findNumbers(nums));
        System.out.println(digits2(0));
        System.out.println(digits(3334));

    }
    static int findNumbers(int[] nums)
    {
        int count=0;
        for(int num:nums)
        {
            if(even(num))
            {
                count ++;
            }
        }
        return count;
    }
    static boolean even(int num)
    {
        int numberofdigits=digits2(num);
        if(numberofdigits%2==0)
        {
            return true;
        }
        return false;
    }
    static int digits(int num)
    {
        if(num <0)
        {
            num=num*-1;
        }
        if(num==0)
        {
            return 1;
        }
        int count=0;
        while(num > 0)
        {   
            count++;
            num=num/10;
        }
        return count;
    }
    static int digits2(int num)
    {
        if(num == 0)
        {
            return 1;
        }
        if(num < 0)
        {
            num=num * -1;
        }
        return (int)(Math.log10(num)) +1;
    }
}
    
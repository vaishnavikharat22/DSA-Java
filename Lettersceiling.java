public class Lettersceiling {
    public static void main(String[] args) {
        char[] letters={'a','b','j','k'};
        char target='b';
        System.out.println(search(letters,target));
    }
    static char search(char[] letters,char target)
    {
        int min=0;
        int max=letters.length-1;
        int mid;
        
        while(min <= max)
        {
            mid=min+(max-min)/2;
            if(target < letters[mid])
            {
                max=mid-1;
            }
            else  
            {
                min=mid+1;
            }
        }

        return letters[min % letters.length];
    }
    
}

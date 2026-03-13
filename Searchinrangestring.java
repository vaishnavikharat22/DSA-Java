public class Searchinrangestring {
    public static void main(String[] args) {
        String str="Vaishnavi";
        char target='h';
        int start=str.indexOf('a');
        int end=str.indexOf('v');
        System.out.println(search( str, target));
    }
    static boolean searchrange(int start, int end)
    {
        
        return false;

    }
    static boolean search(String str, char target)
    {
        if(str.length()==0)
        {
            return false;
        }
        for(int i=0; i<str.length(); i++)
        {
            if(target==str.charAt(i))
            {
                return true;
            }

        }
        return false;
    }
    
}

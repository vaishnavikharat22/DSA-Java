import java.lang.*;
public class LinearSearchstring {
    public static void main(String[] args) {
        String name="vaishnavi";
        char target='n';
        System.out.println(stringsearch( name, target));
    }
    static boolean stringsearch(String name, char target)
    {
        if(name.length()==0)
        {
           return false;
        }
        for(int i=0; i<name.length();i++)
        {
            if(target==name.charAt(i))
            {
                return true;
            }
        }
        return false;

    }
}

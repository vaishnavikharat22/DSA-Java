
import java.util.Scanner;

public class Palindromestring {
    public static void main(String[] args) {

        System.out.println("Enter the String : ");
        Scanner sc= new Scanner(System.in);
        String str = sc.next();
        String name=str.toLowerCase();
        boolean isPalindrome=true;
        int start=0;
        int end=name.length();

        for(start=0; start<end/2; start++)
        {
            if(name.charAt(start)!=name.charAt(end-1-start))
            {
                isPalindrome=false;
                break;
            }
        }

        //for whileloop (int end=name.length()-1)
        // while(start<end)
        // {
        //     if(name.charAt(start)!=name.charAt(end))
        //     {
        //         isPalindrome=false;
        //         break;
        //     }
        //     start++;
        //     end--;
        // }
       if(isPalindrome)
        {
            System.out.println("String is palindrome");
        }
        else
        {
            System.out.println("String is not palindrome");
        }
    }
}

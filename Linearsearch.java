import java.util.Scanner;

public class Linearsearch {
    public static void main(String[] args) {
        int []arr=new int[6];
        int flag=1,num;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter elements of an array : ");
        for(int i=0; i<arr.length; i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter element to search : ");
        num=sc.nextInt();
         
        for(int i=0; i<arr.length; i++)
        {
           if(arr[i]==num)
           {
            flag=2;
            break;
           }
        }

        if(flag==1)
        {
            System.out.println("Element is not present");
        }
        else
        {
            System.out.println("Element is present");
        }
    }
    
}

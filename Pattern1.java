public class Pattern1 {
    public static void main(String[] args) {
        int n=4;
        // patern1(n);
        //  patern2(n);
        //   patern3(n);
          patern4(n);
    }

    static void patern1(int n)
    {
        for(int row=1; row<=n; row++)
        {
            for(int col=1; col<=row; col++)
            {
                System.out.print("* ");
            }
              System.out.println();
        }
    
    }

    static void patern2(int m)
    {
        for(int ro=m; ro>=1; ro--)
        {
             for(int colm=1; colm<=ro; colm++)
             {
                  System.out.print("* ");
             }
            System.out.println();
        }
    }

     static void patern3(int n)
    {
        for(int row=1; row<=n; row++)
        {
            for(int col=1; col<=row; col++)
            {
                System.out.print(col + " ");
            }
              System.out.println();
        }
    
    }
    static void patern4(int n)
    {
        for(int row=0; row<n*2; row++)
        {
            int totalcol;
             if(row>n)
             {
                totalcol=2*n-(row); // or n-(row-n)
             }
             else{
                totalcol=row;
             }
            for(int col=1; col<=totalcol; col++)
            {
             System.out.print("* ");
            }

            System.out.println();
        }
    
    }
}


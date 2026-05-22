public class Subarray 
{
   
    public static void array(int n[])
    {
         
        for(int i=0;i<n.length;i++)
        {
            int start=i;
             int  sum=0;
            for(int j=0;j<n.length;j++)
            {
                int end=j;
                
                for(int k=start;k<=end;k++)
                {
                    System.out.print(n[k]+" ");
                    sum+=n[k];
                }
                System.out.println();
            }
               System.out.println("sum="+sum);
               System.out.println("go to next subarray ");
        }
    }
    public static void main(String[]args)
    {
        int n[]={1,2,3,4,5};
        array(n);
    }
    
}

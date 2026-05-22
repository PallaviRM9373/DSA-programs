public class KadomsSubarray 
{
    public static void main(String[]args)
    {
        int n[]={-2,-3,4,-1,-2,1,5,-3};
        kandomsubarray(n);
    }

    public static void kandomsubarray(int n[])
    {
        int cs=0;
        int ms=Integer.MIN_VALUE;
        for(int i=0;i<n.length;i++)
        {
            cs=cs+n[i];
            if(cs<0)
            {
                cs=0;
            }
            ms=Math.max(cs,ms);
        }
        System.out.println("the maximum subarray sum is :"+ms);
    }
    
}

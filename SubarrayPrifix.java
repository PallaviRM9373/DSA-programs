public class SubarrayPrifix
 {
    public static void main(String[]args)
    {
        int n[]={2,4,6,8,10};
       subarrayPrifixs(n);
    }
   public static void subarrayPrifixs(int n[])
   {
    int currsum=0;
    int maxsum=Integer.MIN_VALUE;
    int prefix[]=new int[n.length];
    prefix[0]=n[0];
    for(int i=1;i<prefix.length;i++)
    {
        prefix [i]=prefix[i-1]+n[i];
    }
    //System.out.println("the prifix array is:"+prefix);
    for(int i=0;i<n.length;i++)
    {
        int star=i;
        for(int j=i;j<n.length;j++)
        {
            int end=j;
            currsum=star==0 ? prefix[end] : prefix[end]-prefix[star-1];
           // System.out.println(currsum);
            if(currsum>maxsum)
            {
                maxsum=currsum;
            }
        }
    }
   }
    
}

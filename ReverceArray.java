public class ReverceArray
 {
    public static void main(String[]args)
    {
        int n[]={2,4,6,8,10};
        reverce(n);
        for(int i=0;i<n.length;i++)
        {
            System.out.println(n[i]);
        }
        System.out.println();

    }
    public static void reverce(int n[])
    {
        int s=0,end=n.length-1;
        while(s<end)
        {
            int temp=n[end];
            n[end]=n[s];
            n[s]=temp;
            s++;
            end--;
        }
    
    }
    
}

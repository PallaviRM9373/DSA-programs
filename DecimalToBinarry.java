public class DecimalToBinarry 
{
    public static void main(String[]args)
    {
        decbin(7);

    }

    // method using

    public static void decbin(int n)
    {
        int pow=0,bin=0;
         //int my=n;
        while(n>0)
        {
            int ld=n%2;
            bin=bin+(ld*(int)Math.pow(10,pow));
            pow++;
            n=n/2;

        }
        System.out.println(bin);
    }
    
}

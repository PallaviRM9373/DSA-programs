public class BinnaryToDecimal
 {
    // Methods using

    public static void bindec(int n)
    {
        int mynum=n;
        int pow=0,decNum=0;
        while(n>0)
        {
            int ld=n%10;
            decNum=decNum + (ld * (int)Math.pow(2,pow));
            n=n/10;
            pow++;

        }
        System.out.println("The binnary number"+mynum+"="+decNum);
    }
    public static void main(String[]args)
    {
         BinnaryToDecimal. bindec(100);
    }
    
}

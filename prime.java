public class prime
 {
    public static void main(String[]arga)
    {
        int n=9;
        int i=2;
        while(i<=n-1)
        {
            if(n%i==0)
            {
                System.out.print(" the given number is  not prime number");
                i++;
                break;
            }
        }
        if(i==n)
        {
            System.out.println(" the given number is  prime number");
        }
    }
    
}

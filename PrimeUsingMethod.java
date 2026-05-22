public class PrimeUsingMethod 
{
    public static void main(String[]args)
    {
     // PrimeUsingMethod sc=new PrimeUsingMethod();
       prime();
           
    }
     static void prime()
     {
        int n=88 ;
        int i=2;
        while(i<=n-1)
        {
            if(n%i==0)
            {
                System.out.println("not prime");
                i++;
            }
        
        }
        System.out.println("prime");

     }
    
}

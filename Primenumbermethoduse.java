
public class Primenumbermethoduse 
{
    public static void main(String[]args)
    {
        int n=3;
          Primenumbermethoduse.prime(n);


    }
    public static void prime(int n)
    {
       // int m=n;
        int i=2;
        while(i<=n-1)
        {
          if(n%i==0)
          {
            System.out.println("not prime");
           
          }
           i++;
        }
        if(i==n)
        {
            System.out.println("prime");
        }
    }
    
}
 
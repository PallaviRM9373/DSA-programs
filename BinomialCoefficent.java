public class BinomialCoefficent
 {
    public static void main(String[]args)
    {
      System.out.println(bincoe(4,2));
    }

    // factorial method

    public static int factorial(int a)
    {
        int f=1;
        for(int i=1;i<=a;i++)
        {
        f=f*i;
        }
        return f;
    }
    public static int bincoe(int n,int r)
    {
        int fact_n=factorial(n);
        int fact_r=factorial(r);
        int fact_nmr=factorial(n-r);
        int bin=fact_n/(fact_r*fact_nmr);
        return bin;
    }
    
}

public class BinnaryMethod 
{

    public void bindec(int bin)
    {
       int pow=0;
        int dec=0;
        int my=bin;
        while(bin>0)
        {
            int ld=bin%10;
            dec=dec+(ld*(int)Math.pow(2,pow));
            pow++;
            bin=bin/10;
        }
        System.out.println("the binnary number "+ my +"="+dec);
    }
    public static void main(String[]args)
    {
        BinnaryMethod b=new BinnaryMethod ();
        b.bindec(101);

    }
    
}

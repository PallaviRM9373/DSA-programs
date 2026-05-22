public class MarkAddition
 {

    public static void ArrayUpdate(int mark[])
    {
        for(int i=0;i<mark.length;i++)
        {
            mark[i]=mark[i]+1;

        }
    }
    public static void main(String[]args)
    {
       int mark[]={90,80,98};
       ArrayUpdate(mark);
       for(int i=0;i<mark.length;i++)
        {
            System.out.println(mark[i]);
        }
  
    }
    
}

public class FunctionOverloading 
{
    public static void main(String[]args)
    {
      int add=sum(2,8);

      System.out.println(add);
       System.out.println(sum(2.5f,2.5f));
    }
     static int sum(int a,int b)
    {
          return a+b;
    }
    static float sum(float a,float b)
    {
        return a+b;
    }
    
}

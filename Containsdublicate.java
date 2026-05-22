//import java.util.*;
public class Containsdublicate 
{
    public static void main(String[]args)
    {
      // System.out.println("enter the given array");
      // Scanner sc=new Scanner(System.in);
       int n[]={1,3,4,5};
       System.out.println(dublicate(n));
    }
    public static boolean dublicate(int n[])
    {
        for(int i=0;i<n.length-1;i++)
        {
            for(int j=i+1;j<n.length;j++)
            {
                if(n[i]==n[j])
                {
                    return true;
                }
            }
        }
        return false;
    }
}

//import java.util.*;
public class LargestNumber 
{
    public static int getLargest(int n[])
    {
        int lar=n[0];
        int small=n[0];
        for(int i=0;i<n.length;i++)
        {
            if(lar<n[i])
            {
              lar=n[i];
            }
            if(small>n[i])
            {
              small=n[i];
            }
           
        }
        System.out.println("the given array in smallest number is :"+small);
        return lar;
    }

    public static void main(String[]args)
    {
     int n[]={1,4,3,6,7};
    System.out.println("the given array in largest number is :"+(getLargest(n)));
     
    }
    
}

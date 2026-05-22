//Given an integer array nums, return true if any value appears at least twice in the 
//array, and return false if every element is distinct.

public class AtlistTwicenumber
{
    public static void main(String[]args)
    {
       int num[]={1,2,3,4};
       System.out.println(duplicate(num));
    }

    public static boolean duplicate(int num[])
  {
    for(int i=0;i<num.length-1;i++)
    {
      for(int j=i+1;j<num.length;j++)
      {
        if(num[i]==num[j])
        {
            return true;
        }
      }
      
    }
    return false;
    }
}
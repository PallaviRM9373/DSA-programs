/* You should have a basic knowledge about Java HashSets before following Approach 2. It will be 
taught to you in later chapters. */ 
import java.util.*;
public class FunctionHash 
{
    public static void main(String[]args)
    {
        int n[]={1,2,3,10};
          boolean result= containsDuplicate(n);
          System.out.println(result);  
    }
public static boolean containsDuplicate(int[] nums)
{ 
HashSet<Integer> set = new HashSet<>(); 
 
for(int i=0; i<nums.length; i++)
{ 
 if(set.contains(nums[i]))
 { 
    return true; 
 } 
 else
  { 
    set.add(nums[i]); 
  } 
}  
return false;
}
} 
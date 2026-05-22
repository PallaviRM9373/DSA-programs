import java.util.Arrays;

public class Anagram 
{
    public static void main(String[]args)
    {
        String s1="earth";
        String s2="heart";

        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
         
        if(s1.length()==s2.length())
        {
         char[] SA1=s1.toCharArray();
         char[] SA2=s2.toCharArray();

         Arrays.sort(SA1);
         Arrays.sort(SA2);

         boolean res=Arrays.equals(SA1,SA2);
         if(res)
         {
            System.out.println("Anagram");
         }
         else{
            System.out.println("no Anagram");
         }
        }
        else{
               System.out.println("no Anagram");
        }
       
        
    }
}

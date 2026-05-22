public class NumberOf 
{
    public static void main(String[]args)
    {
        int n[][]={{1,7,3},
                   {4,5,7}};
                
         int count7=0;
         for(int i=0;i<n.length;i++)
         {
            for(int j=0;j<n[0].length;j++)
            {
                if(n[i][j]==7)
                {
                    count7++;
                }
            }
         }       
          System.out.println("The number of times 7 is present in the array: "+count7);      
       }
    
    
}

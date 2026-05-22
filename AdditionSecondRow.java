public class AdditionSecondRow 
{
    public static void main(String[]args)
    {
        int n[][]={{1,2,3},
                   {4,5,6},
                   {7,8,9}};
         int sum=0; 
          for (int j = 0; j < n[1].length; j++)
           {
            sum = sum + n[1][j];
        }

        System.out.println("The sum of the second row is: " + sum);
    }
        
          
    }
    


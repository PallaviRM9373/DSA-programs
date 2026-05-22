public class DaigonalSum
 {
    public static void main(String[]args)
    {
        int n[][]={{1,2,3},
                   {4,5,6},
                   {7,8,9}};
        int result=diagonal(n);
        System.out.println("the diagonal sum is :"+result);


    }
    public static int diagonal(int n[][])
    {
        int sum=0;
        for(int i=0;i<n.length;i++)
        {
            for(int j=0;j<n.length;j++)
            {
                if(i==j)
                {
                    sum=sum+n[i][j];
                }
                else if(i+j==n.length-1)
                {
                    sum=sum+n[i][j];
                }
            }
        }
        return sum;
    }
    
}

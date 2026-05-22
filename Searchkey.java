public class Searchkey
 {
    public static void main(String[]args)
    {
        int n[][]={{1,2,3},
                   {4,5,6},
                   {7,8,9}};
                   int key=8;
            diagonal(n,key);
     }
    public static void diagonal(int n[][],int k)
    {
        for(int i=0;i<n.length;i++)
        {
            for(int j=0;j<n.length;j++)
            {
                if(n[i][j]==k)
                {
                    System.out.println("the key value index is :["+i+"]["+j+"]");
                }

            }
        }
    }
}

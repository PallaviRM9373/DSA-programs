public class Bubblesort
 {
    public static void main(String[]args)
    {
        int arr[]={5,4,1,3,2};
        bubble(arr);
    }
    public static void bubble(int n[])
    {
        for(int i=0;i<n.length-1;i++)
        {
            for(int j=0;j<n.length-1-i;j++)
            {
                if(n[j]>n[j+1])
                {
                    int temp=n[j];
                    n[j]=n[j+1];
                    n[j+1]=temp;
                }
            }
        }
        for(int i=0;i<n.length;i++)
        {
            System.out.print(n[i]+" ");

        }
        System.out.println();
    }


    
}

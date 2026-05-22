import java.util.Arrays;
public class inbuiltsorted
 {
    public static void main(String[]args)
    {
        int arr[]={4,5,3,2,1};
        Arrays.sort(arr,0,3);
        printArr(arr);

    }
    public static void printArr(int[] n)
    {
         for(int i=0;i<n.length;i++)
        {
            System.out.print(n[i] + " ");
        }
        System.out.println();
    }
    public static void insert(int n[])
    {
        for(int i=1;i<n.length;i++)
        {
            int curr=n[i];
            int preve=i-1;
            while(preve>=0 && n[preve]>curr)
            {
                 n[preve+1]=n[preve];
               preve--;

            }
        }
      
    }
    
}

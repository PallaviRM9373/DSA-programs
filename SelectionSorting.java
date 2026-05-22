public class SelectionSorting
 {
    public static void main(String[]argd)
    {
        int arr[]={4,5,2,3,1};
        selectionSort(arr);
        
    }
    public static void selectionSort(int n[])
    {
       for(int i=0;i<n.length-1;i++)
    {
        int midpos=i;
        for(int j=i+1;j<n.length;j++)
        {
            if(n[midpos]<n[j])
            {
                midpos=j;
            }
        }
        int temp=n[midpos];
        n[midpos]=n[i];
        n[i]=temp;
         System.out.println(n[i]);
    }
    
    }
    
}

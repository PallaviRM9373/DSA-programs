public class LinearSearching 
{
    public static void main(String[]args)
    {
        int arr[]={2,4,6,8,10,12,14};
        int key=11;
        int return_result=linear(arr,key);
        if(return_result==-1)
        {
            System.out.println("not found");
            
        }
        else
        {
             System.out.println("the key value index is :"+return_result);
        }
        

    }
    public static int linear(int arr[],int key)
    {
        for(int i=0;i<=arr.length-1;i++)
        {
            if(arr[i]==key)
            {
                return i;
            }
        }
        return -1;
    }
}

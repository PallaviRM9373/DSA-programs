public class MaxSubarraySum
 {
    public static void main(String[]args)
    {
      int arr[]={2,4,6,8,10};
      maxsub(arr);
      //System.out.println("the maximum subarray sum is :"+result);
      
    }
    public static void maxsub(int arr[])
    {
          int max_sum=Integer.MIN_VALUE;
         
          for(int i=0;i<arr.length;i++)
          {
            int start=i;
            for(int j=i;j<arr.length;j++)
            {
                int end=j;
                 int curr_sum=0;
                for(int k=start;k<=end;k++)
                {
                    curr_sum+=arr[k];
                }
                System.out.println(curr_sum);
                if(curr_sum>max_sum)
                {
                    max_sum=curr_sum;
                }
            }
          }
            System.out.println("the maximum subarray sum is :"+max_sum);
    }
    
}

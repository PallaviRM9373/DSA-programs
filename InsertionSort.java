public class InsertionSort 
{
    public static void main(String[] args)
    {
        int n[] = {1, 4, 1, 3, 2, 4, 3, 7};
        insertion(n);
    }

    public static void insertion(int n[])
    {
        for (int i = 1; i < n.length; i++)
        {
            int curr = n[i];
            int prev = i - 1;
            while (prev >= 0 && n[prev] > curr)
            {
                n[prev + 1] = n[prev];
                prev--;
            }
            n[prev + 1] = curr;
        }

        
        System.out.print("Sorted array: ");
        for (int i = 0; i < n.length; i++) {
            System.out.print(n[i] + " ");
        }
        System.out.println();

        
        for (int i = 0; i < n.length; i++)
        {
            if (i > 0 && n[i] == n[i - 1])
                continue;

            int count = 1;
            for (int j = i + 1; j < n.length; j++)
            {
                if (n[i] == n[j])
                    count++;
            }

            System.out.println(n[i] + " = " + count);
        }
    }
}

import java.util.Scanner;
public class enternumber
 {
    public static void main(String[]args)
    {
        System.out.println("enter the nuber :");
        Scanner sc=new Scanner(System.in);
     do
       {
        int n=sc.nextInt();
        if(n%10==0)
        {
            break;
        }
        System.out.println(n);
        }while(true);
    }

    
}

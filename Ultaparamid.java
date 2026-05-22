//import java.util.Scanner;
public class Ultaparamid
 {
    public static void main(String[]args)
    {
        System.out.println("enter the number");
        //Scanner sc =new Scanner(System.in);
        //int n=sc.nextInt();
        
        for(int i=5;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    
}

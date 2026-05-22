import java.util.Scanner;
public class Continuenumber
 {
    public static void main(String[]args)
    {
        System.out.println("enetr the number :");
        Scanner myobj=new Scanner(System.in);
        do{
            int n=myobj.nextInt();
            if(n%10==0)
            {
                continue;
            }
            System.out.println(n);
        }while(true);
    }
    
}

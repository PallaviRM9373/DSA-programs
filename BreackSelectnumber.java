import java.util.*;
public class BreackSelectnumber {
    public static void main(String[]args){
        System.out.println("enter the number");
        Scanner tt=new Scanner(System.in);
        int num=tt.nextInt();
        for(int i=1;i<=num;i++)
        {
            if(i==4){
               break;
            }
            System.out.println(i);
        }
        System.out.println("welcome to break statement");
       
    }
    
}

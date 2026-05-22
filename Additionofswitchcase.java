import java.util.*;
public class Additionofswitchcase 
{
    public static void main(String[]args)
    {
     System.out.println("enter the two number");
     Scanner bc=new Scanner(System.in);
     int a=bc.nextInt();
     int b=bc.nextInt();
     char  operator=bc.next().charAt(0);
     
     switch(operator){
        case '+': System.out.println(a+b);
        break;
        case '-': System.out.println(a-b);
        break;
        case '*': System.out.println(a*b);
        break;
        case '/': System.out.println(a/b);
        break;
        case '%': System.out.println(a%b);
        break;
        default : System.out.println("the enter is wrong");
            
     }

    }
    
}

//Writea Javaprogramtoinputweeknumber(1-7)andprintdayofweekname
// using switch case


import java.util.*;
public class Weekname 
{
    public static void main(String[]args){
        System.out.println("enter the week no.(1-7)"  );
        Scanner aa=new Scanner(System.in);
        int week=aa.nextInt();

        switch (week) {
            case 1:
              System.out.println("Monday");
                break;
            case 2:
               System.out.println("Tuesday");
               break;
            case 3:
             System.out.println("Wednesday");
              break;
            case 4:
             System.out.println("Thursday");
             break;
            case 5:
              System.out.println("Friday");
               break;
            case 6:
              System.out.println("Saturday");
              break;
            case 7:
              System.out.println("Sunday");
              break;
            default:
                System.out.println("Invalid input! Please enter week number between (1-7)");
        }
    }
    
}

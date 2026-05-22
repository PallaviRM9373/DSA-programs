// Enter cost of 3 items from the user (using float data type)- a pencil, a pen and
// an eraser. You have to output the total cost of the items back to the user as their bill.
// (Add on : You can also try adding 18% gst tax to the items in the bill as an advanced problem)


import java.util.*;
public class Gst {
    public static void main(String[]args)
    {
        System.out.println("enter the data");
        Scanner sc=new Scanner(System.in);
        float pencil=sc.nextFloat();
        float pen=sc.nextFloat();
        float eraser=sc.nextFloat();

        float total=pencil+pen+eraser;
        System.out.println(total);

//can also try adding 18% gst tax to the items in the bill
      
        float newtotal=total+(.18f*total);
        System.out.println(newtotal);
    }
}

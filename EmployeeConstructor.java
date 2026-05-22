public class EmployeeConstructor 
{
    
        String name;
        int n;
     EmployeeConstructor (String name,int n)
    {
        this.name=name;
        this.n=n;
    }
    void display()
    {
        System.out.println("the name is :"+ name +" "+ "the number is :"+n);
    }
    public static void main(String[]args)
    {
      EmployeeConstructor t1 =new EmployeeConstructor ("pallavi",10);
      EmployeeConstructor t2 =new EmployeeConstructor ("pall",20);
      t1.display();
      t2.display();

    }
    
}

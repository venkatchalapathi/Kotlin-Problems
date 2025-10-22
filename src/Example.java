import java.util.Scanner;

public class Example
{

    public static void main(String[] args)
    {
        int a;
        System.out.println("Enter the Number");
        Scanner sc = new Scanner(System.in);
         a=sc.nextInt();

       Example e = new Example();
        e.cool(a);
    }

    public  void cool(int a)
    {

        if(a<=18)
        {
            System.out.println("Room temp is cool");
        }
        else if(a>18 && a<24) //condition 1 || condition 2
        {
            System.out.println("Room temp is Moderate");
        }
        else if(a>=24)
        {
            System.out.println("Room temp is Hot");
        }

    }
}
// you will have to create method/function which will take integer parameter and returns
//1. if the value is less than 18 => Room temp is COOL
//2. if the value is more than 18 and less than 24 => Room is Moderate
//3. if the value is more than 24 => Room is HOT


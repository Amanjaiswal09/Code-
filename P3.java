import java.util.*;
public class P3
{
    public static void main(String []args)
    { 
        {
            System.out.println("Please enter your marks.");
            Scanner scan= new Scanner(System.in);
            int a= scan.nextInt();
                        if(a>90)
            {
                System.out.println("Excellent");
            }
            else if (a>80) 
            {
                System.out.println("Good");
            }
            else if(a>70)
            {
                System.out.println("Fair");
            }
            else if(a>60)
            {
                System.out.println("Meets expectations");
            }
            else
            {
                System.out.println("Below par");
            }
        }

    }
}
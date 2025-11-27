/*import java.util.*;
public class P6
{
    public static void main(String[]args)
    {
        System.out.println("Enter the range of prime number which you want to print.");
        Scanner sc=new Scanner(System.in);
        int lowest=sc.nextInt();
        int highest=sc.nextInt();
        for(int n=lowest; n<=highest; n++)
        {
            int count=0;
            for(int c=2;c*c<=n;c++)
            if(n%c==0)
            {
                count++;
                break;
            }   
                if(count==0)  
                {       
                System.out.println(n);
                }
            
        }
    }

}*/
import java.util.*;
public class P6
{
    public static void main(String[]args)
    {
        System.out.println("Enter the number");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b;
         int count=0;
        for(b=1;b<=a;b++)
        {
            if(a%b==0)
            {
                count++;
            }
            if(count==2)
            {
                System.out.println("Prime");
            }
            else
            {
                System.out.println("Not prime");
            }

        }
    }
}
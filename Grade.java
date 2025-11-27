import java.util.*;
public class Grade 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks you got in exam..");
        int a=sc.nextInt();
        if(a>=90)
            {
                System.out.println("Exellent");
            }
            else if(a>=80 && a<=90)
                {
                    System.out.println("Very good");
                }   
                else if(a>=70 && a<=80)
                    {
                        System.out.println("Good");
                    } 
                    else if (a>=60 && a<=70)
                    {
                        System.out.println("Average");
                    }
                    else
                    {
                        System.out.println("Needs improvement");
                    }
    }    
}
